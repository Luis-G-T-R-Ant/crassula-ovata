package com.jade.servlet;

import com.jade.dao.LessonDAO;
import com.jade.model.Lesson;
import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/lessons")
public class AllLessonsServlet extends HttpServlet {
    private LessonDAO lessonDAO = new LessonDAO();
    private Gson gson = new Gson();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        
        try {
            List<Lesson> lessons = lessonDAO.getAllLessons();
            resp.getWriter().write(gson.toJson(lessons));
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
