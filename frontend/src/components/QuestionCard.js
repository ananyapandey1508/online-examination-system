import React from "react";

function QuestionCard({ question, index, selectedOption, onChange }) {
    return (
        <div className="question-card">
            <h3>
                Q{index + 1}. {question.text}
            </h3>

            <label>
                <input
                    type="radio"
                    name={`question-${question.id}`}
                    value="A"
                    checked={selectedOption === "A"}
                    onChange={() => onChange(question.id, "A")}
                />
                A. {question.optionA}
            </label>

            <label>
                <input
                    type="radio"
                    name={`question-${question.id}`}
                    value="B"
                    checked={selectedOption === "B"}
                    onChange={() => onChange(question.id, "B")}
                />
                B. {question.optionB}
            </label>

            <label>
                <input
                    type="radio"
                    name={`question-${question.id}`}
                    value="C"
                    checked={selectedOption === "C"}
                    onChange={() => onChange(question.id, "C")}
                />
                C. {question.optionC}
            </label>

            <label>
                <input
                    type="radio"
                    name={`question-${question.id}`}
                    value="D"
                    checked={selectedOption === "D"}
                    onChange={() => onChange(question.id, "D")}
                />
                D. {question.optionD}
            </label>
        </div>
    );
}

export default QuestionCard;
