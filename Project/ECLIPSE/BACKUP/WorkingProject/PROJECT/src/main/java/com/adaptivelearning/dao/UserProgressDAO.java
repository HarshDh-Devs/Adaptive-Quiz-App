package com.adaptivelearning.dao;

import java.sql.*;

public class UserProgressDAO {
    public int getCurrentDifficulty(int userId) {
        String sql = "SELECT current_difficulty FROM user_progress WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("current_difficulty");
            } else {
                // Initialize if not exists
                createUserProgress(userId);
                return 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return 1;
        }
    }

    public void updateDifficulty(int userId, int newDifficulty) {
        String sql = "UPDATE user_progress SET current_difficulty = ? WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, newDifficulty);
            stmt.setInt(2, userId);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void createUserProgress(int userId) {
        String sql = "INSERT INTO user_progress (user_id) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}