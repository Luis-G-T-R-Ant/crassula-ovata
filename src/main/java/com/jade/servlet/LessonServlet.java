package com.jade.servlet;

import com.jade.dao.UserDAO;
import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet("/api/lesson/complete")
public class LessonServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private Gson gson = new Gson();
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        
        try {
            Map<String, Object> data = gson.fromJson(req.getReader(), Map.class);
            int userId = ((Double) data.get("userId")).intValue();
            int xpGained = ((Double) data.get("xpGained")).intValue();
            
            userDAO.updateUserProgress(userId, xpGained);
            
            resp.getWriter().write("{\"success\":true}");
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}