package com.adaptivelearning.dao;

import java.sql.*;

import com.adaptivelearning.model.QuizResult;

public class QuizResultDAO {
    public boolean saveQuizResult(QuizResult result) {
        String sql = "INSERT INTO quiz_results (user_id, score, difficulty_level) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, result.getUserId());
            stmt.setInt(2, result.getScore());
            stmt.setInt(3, result.getDifficultyLevel());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public int getCurrentDifficultyLevel(int userId) {
        String sql = "SELECT difficulty_level FROM quiz_results " +
                    "WHERE user_id = ? ORDER BY quiz_date DESC LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            return rs.next() ? rs.getInt("difficulty_level") : 1; // Default to easy (1) if no quizzes taken
        } catch (SQLException e) {
            e.printStackTrace();
            return 1; // Fallback to easy level on error
        }
    }
    public int getLastQuizScore(int userId) {
        String sql = "SELECT score FROM quiz_results WHERE user_id = ? ORDER BY quiz_date DESC LIMIT 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("score");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // indicates no previous quiz
    }
}