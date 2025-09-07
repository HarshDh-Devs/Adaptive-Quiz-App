package com.adaptivelearning.controller;

import com.adaptivelearning.dao.QuestionDAO;
import com.adaptivelearning.dao.UserProgressDAO;
import com.adaptivelearning.model.Question;
import com.adaptivelearning.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user != null) {
            int difficulty = Integer.parseInt(request.getParameter("difficulty"));
            
            QuestionDAO questionDAO = new QuestionDAO();
            List<Question> questions = questionDAO.getQuestionsByDifficulty(difficulty);
            
            // Store questions in session
            session.setAttribute("quizQuestions", questions);
            request.setAttribute("questions", questions);
            request.setAttribute("difficulty", difficulty);
            request.getRequestDispatcher("quiz.jsp").forward(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }
}