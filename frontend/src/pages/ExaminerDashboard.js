import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import Navbar from "../components/Navbar";
import api from "../services/api";

function ExaminerDashboard() {
    const [data, setData] = useState({
        exams: [],
        submissions: [],
        results: []
    });
    const [error, setError] = useState("");

    useEffect(() => {
        const loadDashboard = async () => {
            try {
                const response = await api.get("/api/exams/examiner/dashboard");
                setData(response.data);
            } catch (err) {
                setError(err.response?.data?.error || "Failed to load dashboard");
            }
        };

        loadDashboard();
    }, []);

    return (
        <div className="page">
            <Navbar title="Examiner Dashboard" />

            {error && <div className="error-box">{error}</div>}

            <div className="top-actions">
                <Link className="link-btn" to="/create-exam">Create Exam</Link>
            </div>

            <div className="dashboard-grid">
                <div className="panel">
                    <h3>Created Exams</h3>
                    {data.exams?.length ? (
                        data.exams.map((exam) => (
                            <div key={exam.id} className="item-card">
                                <h4>{exam.title}</h4>
                                <p>Subject: {exam.subject}</p>
                                <p>Start: {exam.startTime?.replace("T", " ")}</p>
                                <p>Duration: {exam.durationMinutes} min</p>
                                <Link className="link-btn" to={`/add-question/${exam.id}`}>
                                    Add Questions
                                </Link>
                            </div>
                        ))
                    ) : (
                        <p>No exams created yet</p>
                    )}
                </div>

                <div className="panel">
                    <h3>Submitted Answer Sheets</h3>
                    {data.submissions?.length ? (
                        data.submissions.map((item) => (
                            <div key={item.id} className="item-card">
                                <h4>{item.exam?.title}</h4>
                                <p>Student: {item.student?.fullName}</p>
                                <p>Score: {item.score} / {item.maxScore}</p>
                                <p>Submitted: {item.submittedAt?.replace("T", " ")}</p>
                                <p>File: {item.uploadedFileName || "Not uploaded"}</p>
                            </div>
                        ))
                    ) : (
                        <p>No submissions yet</p>
                    )}
                </div>

                <div className="panel">
                    <h3>Published Results</h3>
                    {data.results?.length ? (
                        data.results.map((result) => (
                            <div key={result.id} className="item-card">
                                <h4>{result.exam?.title}</h4>
                                <p>Student: {result.student?.fullName}</p>
                                <p>Marks: {result.score} / {result.totalMarks}</p>
                            </div>
                        ))
                    ) : (
                        <p>No results yet</p>
                    )}
                </div>
            </div>
        </div>
    );
}

export default ExaminerDashboard;
