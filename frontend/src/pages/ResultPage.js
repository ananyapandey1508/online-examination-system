import React, { useEffect, useState } from "react";
import { useLocation } from "react-router-dom";
import Navbar from "../components/Navbar";
import api from "../services/api";

function ResultPage() {
    const location = useLocation();
    const [results, setResults] = useState([]);
    const [error, setError] = useState("");
    const latestAttempt = location.state?.latestAttempt;

    useEffect(() => {
        const loadResults = async () => {
            try {
                const response = await api.get("/api/results/my");
                setResults(response.data || []);
            } catch (err) {
                setError(err.response?.data?.error || "Failed to load results");
            }
        };

        loadResults();
    }, []);

    return (
        <div className="page">
            <Navbar title="Results" />

            {error && <div className="error-box">{error}</div>}

            {latestAttempt && (
                <div className="success-box">
                    Exam submitted successfully. Score: {latestAttempt.score} / {latestAttempt.maxScore}
                </div>
            )}

            <div className="panel">
                <h3>My Results</h3>
                {results.length ? (
                    results.map((result) => (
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
    );
}

export default ResultPage;
