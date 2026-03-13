import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import api from "../services/api";

function CreateExam() {
    const navigate = useNavigate();
    const [form, setForm] = useState({
        title: "",
        subject: "",
        startTime: "",
        durationMinutes: "",
        instructions: "",
        requiresAnswerSheet: false,
        questions: [
            {
                text: "",
                optionA: "",
                optionB: "",
                optionC: "",
                optionD: "",
                correctOption: "",
                marks: ""
            }
        ]
    });
    const [error, setError] = useState("");

    const handleFormChange = (e) => {
        const { name, value, type, checked } = e.target;
        setForm({
            ...form,
            [name]: type === "checkbox" ? checked : value
        });
    };

    const handleQuestionChange = (index, e) => {
        const updatedQuestions = [...form.questions];
        updatedQuestions[index][e.target.name] = e.target.value;
        setForm({ ...form, questions: updatedQuestions });
    };

    const addQuestion = () => {
        setForm({
            ...form,
            questions: [
                ...form.questions,
                {
                    text: "",
                    optionA: "",
                    optionB: "",
                    optionC: "",
                    optionD: "",
                    correctOption: "",
                    marks: ""
                }
            ]
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            const payload = {
                ...form,
                durationMinutes: Number(form.durationMinutes),
                questions: form.questions.map((q) => ({
                    ...q,
                    marks: Number(q.marks)
                }))
            };

            const response = await api.post("/api/exams/create", payload);
            navigate(`/add-question/${response.data.id}`);
        } catch (err) {
            setError(err.response?.data?.error || "Failed to create exam");
        }
    };

    return (
        <div className="page">
            <Navbar title="Create Exam" />

            {error && <div className="error-box">{error}</div>}

            <div className="panel wide-panel">
                <form onSubmit={handleSubmit}>
                    <input
                        type="text"
                        name="title"
                        placeholder="Exam Title"
                        value={form.title}
                        onChange={handleFormChange}
                        required
                    />
                    <input
                        type="text"
                        name="subject"
                        placeholder="Subject"
                        value={form.subject}
                        onChange={handleFormChange}
                        required
                    />
                    <input
                        type="datetime-local"
                        name="startTime"
                        value={form.startTime}
                        onChange={handleFormChange}
                        required
                    />
                    <input
                        type="number"
                        name="durationMinutes"
                        placeholder="Duration in minutes"
                        value={form.durationMinutes}
                        onChange={handleFormChange}
                        required
                    />
                    <textarea
                        name="instructions"
                        placeholder="Instructions"
                        value={form.instructions}
                        onChange={handleFormChange}
                    />

                    <label className="checkbox-label">
                        <input
                            type="checkbox"
                            name="requiresAnswerSheet"
                            checked={form.requiresAnswerSheet}
                            onChange={handleFormChange}
                        />
                        Requires answer sheet upload
                    </label>

                    {form.questions.map((question, index) => (
                        <div className="question-card" key={index}>
                            <h3>Question {index + 1}</h3>
                            <textarea
                                name="text"
                                placeholder="Question text"
                                value={question.text}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="text"
                                name="optionA"
                                placeholder="Option A"
                                value={question.optionA}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="text"
                                name="optionB"
                                placeholder="Option B"
                                value={question.optionB}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="text"
                                name="optionC"
                                placeholder="Option C"
                                value={question.optionC}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="text"
                                name="optionD"
                                placeholder="Option D"
                                value={question.optionD}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="text"
                                name="correctOption"
                                placeholder="Correct Option (A/B/C/D)"
                                value={question.correctOption}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                            <input
                                type="number"
                                name="marks"
                                placeholder="Marks"
                                value={question.marks}
                                onChange={(e) => handleQuestionChange(index, e)}
                                required
                            />
                        </div>
                    ))}

                    <button type="button" onClick={addQuestion}>Add Another Question</button>
                    <button type="submit">Create Exam</button>
                </form>
            </div>
        </div>
    );
}

export default CreateExam;
