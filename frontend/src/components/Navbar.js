import React from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

function Navbar({ title }) {
    const navigate = useNavigate();

    const handleLogout = async () => {
        try {
            await api.post("/api/auth/logout");
        } catch (error) {
            console.error(error);
        } finally {
            navigate("/");
        }
    };

    return (
        <div className="navbar">
            <h2>{title}</h2>
            <button onClick={handleLogout}>Logout</button>
        </div>
    );
}

export default Navbar;
