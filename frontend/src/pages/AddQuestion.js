import React, { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import api from "../services/api";

function AddQuestion() {
    const { examId } = useParams();
    const navigate = useNavigate();
    const [question, setQuestion] = useState({
        text: "",
        optionA: "",
        optionB: "",
        optionC: "",
        optionD: "",
        correctOption: "",
        marks: ""
    });
    const [error, setError] = useState("");
    const [message, setMessage] = useState("");

    const handleChange = (e) => {
        setQuestion({ ...question, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");
        setMessage("");

        try {
            await api.post(`/api/questions/exam/${examId}`, {
                ...question,
                marks: Number(question.marks)
            });

            setMessage("Question added successfully");
            setQuestion({
                text: "",
                optionA: "",
                optionB: "",
                optionC: "",
                optionD: "",
                correctOption: "",
                marks: ""
            });
        } catch (err) {
            setError(err.response?.data?.error || "Failed to add question");
        }
    };

    return (
        <div className="page">
            <Navbar title="Add Question" />

            {error && <div className="error-box">{error}</div>}
            {message && <div className="success-box">{message}</div>}

            <div className="panel wide-panel">
                <form onSubmit={handleSubmit}>
                    <textarea
                        name="text"
                        placeholder="Question text"
                        value={question.text}
                        onChange={handleChange}
                        required
                    />
                    <input type="text" name="optionA" placeholder="Option A" value={question.optionA} onChange={handleChange} required />
                    <input type="text" name="optionB" placeholder="Option B" value={question.optionB} onChange={handleChange} required />
                    <input type="text" name="optionC" placeholder="Option C" value={question.optionC} onChange={handleChange} required />
                    <input type="text" name="optionD" placeholder="Option D" value={question.optionD} onChange={handleChange} required />
                    <input type="text" name="correctOption" placeholder="Correct Option (A/B/C/D)" value={question.correctOption} onChange={handleChange} required />
                    <input type="number" name="marks" placeholder="Marks" value={question.marks} onChange={handleChange} required />
                    <button type="submit">Add Question</button>
                    <button type="button" onClick={() => navigate("/examiner/dashboard")}>
                        Back to Dashboard
                    </button>
                </form>
            </div>
        </div>
    );
}

export default AddQuestion;
