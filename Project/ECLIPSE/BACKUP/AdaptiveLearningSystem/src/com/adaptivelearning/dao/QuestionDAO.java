package com.adaptivelearning.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.adaptivelearning.model.Question;

public class QuestionDAO {
    public List<Question> getQuestionsByDifficulty(int difficultyLevel, int limit) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE difficulty_level = ? ORDER BY RAND() LIMIT ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, difficultyLevel);
            stmt.setInt(2, limit);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Question question = new Question(
                    rs.getString("question_text"),
                    rs.getString("option_a"),
                    rs.getString("option_b"),
                    rs.getString("option_c"),
                    rs.getString("option_d"),
                    rs.getString("correct_answer").charAt(0),
                    rs.getInt("difficulty_level")
                );
                question.setQuestionId(rs.getInt("question_id"));
                questions.add(question);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }
}