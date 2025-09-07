package com.adaptivelearning.controller;

import com.adaptivelearning.dao.QuestionDAO;
import com.adaptivelearning.dao.UserProgressDAO;
import com.adaptivelearning.model.Question;
import com.adaptivelearning.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 1. Get and validate difficulty level
            String difficultyParam = request.getParameter("difficulty");
            if (difficultyParam == null || difficultyParam.isEmpty()) {
                throw new ServletException("Missing difficulty level");
            }
            int difficulty = Integer.parseInt(difficultyParam);
            
            // 2. Retrieve questions from session
            List<Question> questions = (List<Question>) session.getAttribute("quizQuestions");
            if (questions == null || questions.isEmpty()) {
                throw new ServletException("Quiz questions not found");
            }
            
            // 3. Collect and validate answers
            String[] answers = new String[questions.size()];
            for (int i = 0; i < questions.size(); i++) {
                answers[i] = request.getParameter("answer" + i);
                if (answers[i] == null || answers[i].isEmpty()) {
                    throw new ServletException("Missing answer for question " + (i + 1));
                }
            }
            
            // 4. Calculate score
            int score = calculateScore(questions, answers);
            
            // 5. Adjust difficulty
            int newDifficulty = adjustDifficulty(difficulty, score);
            
            // 6. Update user progress
            UserProgressDAO progressDAO = new UserProgressDAO();
            progressDAO.updateDifficulty(user.getId(), newDifficulty);
            
            // 7. Clear session quiz data
            session.removeAttribute("quizQuestions");
            
            // 8. Forward to result page
            request.setAttribute("score", score);
            request.setAttribute("newDifficulty", newDifficulty);
            request.getRequestDispatcher("result.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            handleError(request, response, "Invalid input format: " + e.getMessage());
        } catch (ServletException e) {
            handleError(request, response, e.getMessage());
        }
    }

    private int calculateScore(List<Question> questions, String[] userAnswers) 
            throws NumberFormatException {
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            int userAnswer = Integer.parseInt(userAnswers[i]);
            if (userAnswer == questions.get(i).getCorrectAnswer()) {
                score++;
            }
        }
        return (int) Math.round((score * 100.0) / questions.size());
    }

    private int adjustDifficulty(int currentDifficulty, int score) {
        if (score >= 80) {
            return Math.min(currentDifficulty + 1, 3);
        } else if (score <= 50) {
            return Math.max(currentDifficulty - 1, 1);
        }
        return currentDifficulty;
    }

    private void handleError(HttpServletRequest request, HttpServletResponse response, String message) 
            throws ServletException, IOException {
        request.setAttribute("error", message);
        request.getRequestDispatcher("error.jsp").forward(request, response);
    }
}