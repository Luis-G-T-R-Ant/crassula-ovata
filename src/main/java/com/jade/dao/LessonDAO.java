package com.jade.dao;

import com.jade.db.DatabaseConnection;
import com.jade.model.Lesson;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LessonDAO {
    
    public List<Lesson> getAllLessons() throws SQLException {
        List<Lesson> lessons = new ArrayList<>();
        String sql = "SELECT * FROM lessons ORDER BY lesson_order";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Lesson lesson = new Lesson();
                lesson.setId(rs.getInt("id"));
                lesson.setTitle(rs.getString("title"));
                lesson.setIcon(rs.getString("icon"));
                lesson.setColor(rs.getString("color"));
                lesson.setXp(rs.getInt("xp"));
                lesson.setOrder(rs.getInt("lesson_order"));
                lessons.add(lesson);
            }
        }
        return lessons;
    }
    
    public Lesson getLessonById(int id) throws SQLException {
        String sql = "SELECT * FROM lessons WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Lesson lesson = new Lesson();
                lesson.setId(rs.getInt("id"));
                lesson.setTitle(rs.getString("title"));
                lesson.setIcon(rs.getString("icon"));
                lesson.setColor(rs.getString("color"));
                lesson.setXp(rs.getInt("xp"));
                lesson.setOrder(rs.getInt("lesson_order"));
                return lesson;
            }
        }
        return null;
    }
}
