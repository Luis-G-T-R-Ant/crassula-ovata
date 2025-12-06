package com.jade.servlet;

import com.jade.dao.UserDAO;
import com.jade.model.User;
import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/api/user/*")
public class UserServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private Gson gson = new Gson();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        
        String pathInfo = req.getPathInfo();
        
        try {
            if (pathInfo != null && pathInfo.length() > 1) {
                int userId = Integer.parseInt(pathInfo.substring(1));
                User user = userDAO.getUserById(userId);
                
                if (user != null) {
                    resp.getWriter().write(gson.toJson(user));
                } else {
                    resp.setStatus(404);
                    resp.getWriter().write("{\"error\":\"User not found\"}");
                }
            }
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        
        try {
            User user = gson.fromJson(req.getReader(), User.class);
            int userId = userDAO.createUser(user);
            user.setId(userId);
            
            resp.setStatus(201);
            resp.getWriter().write(gson.toJson(user));
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
