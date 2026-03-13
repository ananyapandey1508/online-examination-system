import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import Navbar from "../components/Navbar";
import api from "../services/api";

function Dashboard() {
    const [data, setData] = useState({
        upcomingExams: [],
        examHistory: [],
        results: []
    });
    const [error, setError] = useState("");

    useEffect(() => {
        const loadDashboard = async () => {
            try {
                const response = await api.get("/api/exams/student/dashboard");
                setData(response.data);
            } catch (err) {
                setError(err.response?.data?.error || "Failed to load dashboard");
            }
        };

        loadDashboard();
    }, []);

    return (
        <div className="page">
            <Navbar title="Student Dashboard" />

            {error && <div className="error-box">{error}</div>}

            <div className="dashboard-grid">
                <div className="panel">
                    <h3>Upcoming Exams</h3>
                    {data.upcomingExams?.length ? (
                        data.upcomingExams.map((exam) => (
                            <div key={exam.id} className="item-card">
                                <h4>{exam.title}</h4>
                                <p>Subject: {exam.subject}</p>
                                <p>Start: {exam.startTime?.replace("T", " ")}</p>
                                <p>Duration: {exam.durationMinutes} min</p>
                                <Link className="link-btn" to={`/exam/${exam.id}`}>
                                    Attempt Exam
                                </Link>
                            </div>
                        ))
                    ) : (
                        <p>No upcoming exams</p>
                    )}
                </div>

                <div className="panel">
                    <h3>Exam History</h3>
                    {data.examHistory?.length ? (
                        data.examHistory.map((item) => (
                            <div key={item.id} className="item-card">
                                <h4>{item.exam?.title}</h4>
                                <p>Submitted: {item.submittedAt?.replace("T", " ")}</p>
                                <p>Score: {item.score} / {item.maxScore}</p>
                            </div>
                        ))
                    ) : (
                        <p>No exam history</p>
                    )}
                </div>

                <div className="panel">
                    <h3>Results / Marks</h3>
                    {data.results?.length ? (
                        data.results.map((result) => (
                            <div key={result.id} className="item-card">
                                <h4>{result.exam?.title}</h4>
                                <p>Marks: {result.score} / {result.totalMarks}</p>
                                <p>Published: {result.publishedAt?.replace("T", " ")}</p>
                            </div>
                        ))
                    ) : (
                        <p>No results available</p>
                    )}
                </div>
            </div>
        </div>
    );
}

export default Dashboard;
