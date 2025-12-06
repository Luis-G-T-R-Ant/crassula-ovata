package com.jade.dao;

import com.jade.db.DatabaseConnection;
import com.jade.model.User;
import java.sql.*;

public class UserDAO {
    
    public User getUserById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setLevel(rs.getInt("level"));
                user.setXp(rs.getInt("xp"));
                user.setStreak(rs.getInt("streak"));
                user.setTotalPoints(rs.getInt("total_points"));
                return user;
            }
        }
        return null;
    }
    
    public int createUser(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, level, xp, streak, total_points) VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setInt(3, user.getLevel());
            stmt.setInt(4, user.getXp());
            stmt.setInt(5, user.getStreak());
            stmt.setInt(6, user.getTotalPoints());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        }
        return -1;
    }
    
    public void updateUserProgress(int userId, int xpGained) throws SQLException {
        String sql = "UPDATE users SET xp = xp + ?, total_points = total_points + ?, streak = streak + 1 WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, xpGained);
            stmt.setInt(2, xpGained);
            stmt.setInt(3, userId);
            stmt.executeUpdate();
        }
    }
}