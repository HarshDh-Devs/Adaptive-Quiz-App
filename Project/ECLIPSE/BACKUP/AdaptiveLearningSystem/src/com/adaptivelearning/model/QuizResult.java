package com.adaptivelearning.model;

import java.sql.Timestamp;

public class QuizResult {
    private int resultId;
    private int userId;
    private Timestamp quizDate;
    private int score;
    private int difficultyLevel;

    public QuizResult() {}

    public QuizResult(int userId, int score, int difficultyLevel) {
        this.userId = userId;
        this.score = score;
        this.difficultyLevel = difficultyLevel;
    }

    // Getters and Setters
    public int getResultId() { return resultId; }
    public void setResultId(int resultId) { this.resultId = resultId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public Timestamp getQuizDate() { return quizDate; }
    public void setQuizDate(Timestamp quizDate) { this.quizDate = quizDate; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(int difficultyLevel) { this.difficultyLevel = difficultyLevel; }
}