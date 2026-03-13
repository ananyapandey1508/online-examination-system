import React, { useEffect, useRef, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import QuestionCard from "../components/QuestionCard";
import Timer from "../components/Timer";
import api from "../services/api";

function ExamPage() {
    const { examId } = useParams();
    const navigate = useNavigate();
    const [exam, setExam] = useState(null);
    const [questions, setQuestions] = useState([]);
    const [answers, setAnswers] = useState({});
    const [file, setFile] = useState(null);
    const [error, setError] = useState("");
    const submittingRef = useRef(false);

    useEffect(() => {
        const loadExam = async () => {
            try {
                const response = await api.get(`/api/exams/${examId}`);
                setExam(response.data.exam);
                setQuestions(response.data.questions || []);
            } catch (err) {
                setError(err.response?.data?.error || "Failed to load exam");
            }
        };

        loadExam();
    }, [examId]);

    const handleAnswerChange = (questionId, selectedOption) => {
        setAnswers((prev) => ({
            ...prev,
            [questionId]: selectedOption
        }));
    };

    const submitExam = async () => {
        if (submittingRef.current) {
            return;
        }

        submittingRef.current = true;
        setError("");

        try {
            const formData = new FormData();
            const formattedAnswers = questions.map((question) => ({
                questionId: question.id,
                selectedOption: answers[question.id] || null
            }));

            formData.append("answers", JSON.stringify({ answers: formattedAnswers }));

            if (file) {
                formData.append("answerSheet", file);
            }

            const response = await api.post(`/api/exams/${examId}/submit`, formData, {
                headers: { "Content-Type": "multipart/form-data" }
            });

            navigate("/results", {
                state: { latestAttempt: response.data }
            });
        } catch (err) {
            setError(err.response?.data?.error || "Failed to submit exam");
            submittingRef.current = false;
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        await submitExam();
    };

    return (
        <div className="page">
            <Navbar title="Attempt Exam" />

            {error && <div className="error-box">{error}</div>}

            {exam && (
                <div className="panel wide-panel">
                    <h2>{exam.title}</h2>
                    <p>Subject: {exam.subject}</p>
                    <p>Instructions: {exam.instructions}</p>
                    <Timer durationMinutes={exam.durationMinutes} onTimeUp={submitExam} />

                    <form onSubmit={handleSubmit}>
                        {questions.map((question, index) => (
                            <QuestionCard
                                key={question.id}
                                question={question}
                                index={index}
                                selectedOption={answers[question.id]}
                                onChange={handleAnswerChange}
                            />
                        ))}

                        {exam.requiresAnswerSheet && (
                            <div className="upload-box">
                                <label>Upload Answer Sheet</label>
                                <input
                                    type="file"
                                    onChange={(e) => setFile(e.target.files[0])}
                                />
                            </div>
                        )}

                        <button type="submit">Submit Exam</button>
                    </form>
                </div>
            )}
        </div>
    );
}

export default ExamPage;
