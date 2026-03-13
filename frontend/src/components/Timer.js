import React, { useEffect, useState } from "react";

function Timer({ durationMinutes, onTimeUp }) {
    const [secondsLeft, setSecondsLeft] = useState((durationMinutes || 0) * 60);

    useEffect(() => {
        setSecondsLeft((durationMinutes || 0) * 60);
    }, [durationMinutes]);

    useEffect(() => {
        if (secondsLeft <= 0) {
            if (onTimeUp) {
                onTimeUp();
            }
            return;
        }

        const timer = setInterval(() => {
            setSecondsLeft((prev) => prev - 1);
        }, 1000);

        return () => clearInterval(timer);
    }, [secondsLeft, onTimeUp]);

    const minutes = Math.floor(secondsLeft / 60);
    const seconds = secondsLeft % 60;

    return (
        <div className="timer">
            Time Left: {minutes}:{String(seconds).padStart(2, "0")}
        </div>
    );
}

export default Timer;
