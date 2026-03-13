import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../services/api";

function Login() {
    const navigate = useNavigate();
    const [form, setForm] = useState({ email: "", password: "" });
    const [error, setError] = useState("");

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");

        try {
            const response = await api.post("/api/auth/login", form);
            const user = response.data;

            if (user.role === "STUDENT") {
                navigate("/student/dashboard");
            } else if (user.role === "EXAMINER") {
                navigate("/examiner/dashboard");
            }
        } catch (err) {
            setError(err.response?.data?.error || "Login failed");
        }
    };

    return (
        <div className="auth-container">
            <div className="auth-card">
                <h1>Online Examination System</h1>
                <p>Login to continue</p>

                {error && <div className="error-box">{error}</div>}

                <form onSubmit={handleSubmit}>
                    <input
                        type="email"
                        name="email"
                        placeholder="Email"
                        value={form.email}
                        onChange={handleChange}
                        required
                    />
                    <input
                        type="password"
                        name="password"
                        placeholder="Password"
                        value={form.password}
                        onChange={handleChange}
                        required
                    />
                    <button type="submit">Login</button>
                </form>

                <div className="demo-box">
                    <p>Student: student@example.com / 1234</p>
                    <p>Examiner: examiner@example.com / 1234</p>
                </div>

                <p className="switch-link">
                    New user? <Link to="/register">Register here</Link>
                </p>
            </div>
        </div>
    );
}

export default Login;
