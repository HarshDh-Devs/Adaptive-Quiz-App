package com.adaptivelearning.controller;

import com.adaptivelearning.dao.UserProgressDAO;
import com.adaptivelearning.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user != null) {
            UserProgressDAO progressDAO = new UserProgressDAO();
            int difficulty = progressDAO.getCurrentDifficulty(user.getId());
            request.setAttribute("difficulty", difficulty); // This line is crucial
            request.getRequestDispatcher("home.jsp").forward(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }
}