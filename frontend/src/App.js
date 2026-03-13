import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import ExaminerDashboard from "./pages/ExaminerDashboard";
import CreateExam from "./pages/CreateExam";
import AddQuestion from "./pages/AddQuestion";
import ExamPage from "./pages/ExamPage";
import ResultPage from "./pages/ResultPage";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Login />} />
                <Route path="/register" element={<Register />} />
                <Route path="/student/dashboard" element={<Dashboard />} />
                <Route path="/examiner/dashboard" element={<ExaminerDashboard />} />
                <Route path="/create-exam" element={<CreateExam />} />
                <Route path="/add-question/:examId" element={<AddQuestion />} />
                <Route path="/exam/:examId" element={<ExamPage />} />
                <Route path="/results" element={<ResultPage />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;
