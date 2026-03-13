package com.exam.service;

import com.exam.dto.CreateExamRequest;
import com.exam.dto.ExamSubmissionRequest;
import com.exam.model.Exam;
import com.exam.model.ExamAttempt;
import com.exam.model.Question;
import com.exam.model.Result;
import com.exam.model.StudentAnswer;
import com.exam.model.User;
import com.exam.repository.ExamAttemptRepository;
import com.exam.repository.ExamRepository;
import com.exam.repository.QuestionRepository;
import com.exam.repository.ResultRepository;
import com.exam.repository.StudentAnswerRepository;
import com.exam.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExamService {

    private final ExamRepository examRepository;
    private final QuestionRepository questionRepository;
    private final ExamAttemptRepository examAttemptRepository;
    private final StudentAnswerRepository studentAnswerRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    public ExamService(ExamRepository examRepository,
                       QuestionRepository questionRepository,
                       ExamAttemptRepository examAttemptRepository,
                       StudentAnswerRepository studentAnswerRepository,
                       ResultRepository resultRepository,
                       UserRepository userRepository) {
        this.examRepository = examRepository;
        this.questionRepository = questionRepository;
        this.examAttemptRepository = examAttemptRepository;
        this.studentAnswerRepository = studentAnswerRepository;
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
    }

    public Map<String, Object> getStudentDashboard(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Exam> upcomingExams = examRepository.findByStartTimeAfterOrderByStartTimeAsc(LocalDateTime.now());
        List<ExamAttempt> history = examAttemptRepository.findByStudentOrderBySubmittedAtDesc(student);
        List<Result> results = resultRepository.findByStudentOrderByPublishedAtDesc(student);

        Map<String, Object> response = new HashMap<>();
        response.put("student", student);
        response.put("upcomingExams", upcomingExams);
        response.put("examHistory", history);
        response.put("results", results);
        return response;
    }

    public Map<String, Object> getExaminerDashboard(Long examinerId) {
        User examiner = userRepository.findById(examinerId)
                .orElseThrow(() -> new RuntimeException("Examiner not found"));

        List<Exam> exams = examRepository.findByCreatedByOrderByStartTimeDesc(examiner);
        List<ExamAttempt> submissions = examAttemptRepository.findByExamInOrderBySubmittedAtDesc(exams);
        List<Result> results = resultRepository.findByExamInOrderByPublishedAtDesc(exams);

        Map<String, Object> response = new HashMap<>();
        response.put("examiner", examiner);
        response.put("exams", exams);
        response.put("submissions", submissions);
        response.put("results", results);
        return response;
    }

    public Exam createExam(Long examinerId, CreateExamRequest request) {
        User examiner = userRepository.findById(examinerId)
                .orElseThrow(() -> new RuntimeException("Examiner not found"));

        Exam exam = new Exam();
        exam.setTitle(request.getTitle());
        exam.setSubject(request.getSubject());
        exam.setStartTime(LocalDateTime.parse(request.getStartTime()));
        exam.setDurationMinutes(request.getDurationMinutes());
        exam.setInstructions(request.getInstructions());
        exam.setRequiresAnswerSheet(request.isRequiresAnswerSheet());
        exam.setCreatedBy(examiner);

        Exam savedExam = examRepository.save(exam);

        if (request.getQuestions() != null) {
            for (CreateExamRequest.QuestionInput input : request.getQuestions()) {
                Question question = new Question();
                question.setExam(savedExam);
                question.setText(input.getText());
                question.setOptionA(input.getOptionA());
                question.setOptionB(input.getOptionB());
                question.setOptionC(input.getOptionC());
                question.setOptionD(input.getOptionD());
                question.setCorrectOption(input.getCorrectOption());
                question.setMarks(input.getMarks());
                questionRepository.save(question);
            }
        }

        return savedExam;
    }

    public Map<String, Object> getExamDetails(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<Question> questions = questionRepository.findByExamIdOrderByIdAsc(examId);

        Map<String, Object> response = new HashMap<>();
        response.put("exam", exam);
        response.put("questions", questions);
        return response;
    }

    public ExamAttempt submitExam(Long studentId,
                                  Long examId,
                                  ExamSubmissionRequest request,
                                  MultipartFile answerSheet) throws IOException {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<Question> questions = questionRepository.findByExamIdOrderByIdAsc(examId);

        List<ExamAttempt> existingAttempts = examAttemptRepository.findByExamAndStudent(exam, student);
        if (!existingAttempts.isEmpty()) {
            throw new RuntimeException("You have already submitted this exam");
        }

        Map<Long, String> submittedAnswers = new HashMap<>();
        if (request != null && request.getAnswers() != null) {
            for (ExamSubmissionRequest.AnswerItem item : request.getAnswers()) {
                submittedAnswers.put(item.getQuestionId(), item.getSelectedOption());
            }
        }

        int score = 0;
        int totalMarks = 0;

        ExamAttempt attempt = new ExamAttempt();
        attempt.setExam(exam);
        attempt.setStudent(student);
        attempt.setSubmittedAt(LocalDateTime.now());

        if (answerSheet != null && !answerSheet.isEmpty()) {
            Files.createDirectories(Path.of("uploads"));
            String fileName = System.currentTimeMillis() + "_" + answerSheet.getOriginalFilename();
            Files.write(Path.of("uploads", fileName), answerSheet.getBytes());
            attempt.setUploadedFileName(fileName);
        }

        for (Question question : questions) {
            totalMarks += question.getMarks() == null ? 0 : question.getMarks();

            String selectedOption = submittedAnswers.get(question.getId());
            if (selectedOption != null && question.getCorrectOption() != null
                    && selectedOption.equalsIgnoreCase(question.getCorrectOption())) {
                score += question.getMarks() == null ? 0 : question.getMarks();
            }
        }

        attempt.setScore(score);
        attempt.setMaxScore(totalMarks);
        ExamAttempt savedAttempt = examAttemptRepository.save(attempt);

        for (Question question : questions) {
            StudentAnswer answer = new StudentAnswer();
            answer.setAttempt(savedAttempt);
            answer.setQuestion(question);
            answer.setSelectedOption(submittedAnswers.get(question.getId()));
            studentAnswerRepository.save(answer);
        }

        Result result = new Result();
        result.setExam(exam);
        result.setStudent(student);
        result.setScore(score);
        result.setTotalMarks(totalMarks);
        result.setPublishedAt(LocalDateTime.now());
        resultRepository.save(result);

        return savedAttempt;
    }
}
