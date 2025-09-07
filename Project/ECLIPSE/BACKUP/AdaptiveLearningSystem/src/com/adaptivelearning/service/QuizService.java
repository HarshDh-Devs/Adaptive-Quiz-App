package com.adaptivelearning.service;

import com.adaptivelearning.dao.QuestionDAO;
import com.adaptivelearning.dao.QuizResultDAO;
import com.adaptivelearning.model.Question;
import com.adaptivelearning.model.QuizResult;
import java.util.List;
import java.util.Scanner;

public class QuizService {
    // Constants for difficulty thresholds
    private static final int HARD_THRESHOLD = 4;    // 80% (4/5 correct)
    private static final int MEDIUM_THRESHOLD = 2;  // 40% (2/5 correct)
    private static final int QUESTIONS_PER_QUIZ = 5;
    
    private final QuestionDAO questionDao;
    private final QuizResultDAO quizResultDao;
    
    public QuizService() {
        this.questionDao = new QuestionDAO();
        this.quizResultDao = new QuizResultDAO();
    }

    public void takeQuiz(int userId) {
        int difficultyLevel = determineDifficultyLevel(userId);
        displayQuizHeader(difficultyLevel);
        
        List<Question> questions = questionDao.getQuestionsByDifficulty(difficultyLevel, QUESTIONS_PER_QUIZ);
        if (questions.isEmpty()) {
            System.out.println("No questions available for this difficulty level.");
            return;
        }
        
        int score = conductQuiz(questions);
        saveAndDisplayResults(userId, score, difficultyLevel, questions.size());
    }
    
    private void displayQuizHeader(int difficultyLevel) {
        System.out.println("\n=== Quiz Starting ===");
        System.out.printf("Your quiz difficulty level: %s (Level %d)%n",
                         getDifficultyName(difficultyLevel), difficultyLevel);
    }
    
    private int conductQuiz(List<Question> questions) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;
        
        for (Question question : questions) {
            displayQuestion(question);
            char answer = getValidAnswer(scanner);
            score += evaluateAnswer(question, answer) ? 1 : 0;
        }
        return score;
    }
    
    private void displayQuestion(Question question) {
        System.out.printf("%n%s%nA. %s%nB. %s%nC. %s%nD. %s%n",
                        question.getQuestionText(),
                        question.getOptionA(),
                        question.getOptionB(),
                        question.getOptionC(),
                        question.getOptionD());
    }
    
    private char getValidAnswer(Scanner scanner) {
        while (true) {
            System.out.print("Your answer (A/B/C/D): ");
            String input = scanner.nextLine().toUpperCase();
            if (input.matches("[A-D]")) {
                return input.charAt(0);
            }
            System.out.println("Invalid input! Please enter A, B, C, or D.");
        }
    }
    
    private boolean evaluateAnswer(Question question, char answer) {
        if (answer == question.getCorrectAnswer()) {
            System.out.println("✓ Correct!");
            return true;
        }
        System.out.printf("✗ Incorrect! The correct answer is %s%n", question.getCorrectAnswer());
        return false;
    }
    
    private void saveAndDisplayResults(int userId, int score, int difficultyLevel, int totalQuestions) {
        double percentage = (double) score / totalQuestions * 100;
        System.out.printf("%n=== Quiz Results ===%nScore: %d/%d (%.1f%%)%n", 
                        score, totalQuestions, percentage);
        System.out.println("New difficulty for next quiz: " + 
                         getDifficultyName(calculateNextDifficulty(score)));
        
        QuizResult result = new QuizResult(userId, score, difficultyLevel);
        quizResultDao.saveQuizResult(result);
    }
    
    public String getCurrentDifficultyStatus(int userId) {
        int level = getCurrentDifficultyLevel(userId);
        return String.format("Current Difficulty: %s (Level %d)", 
                           getDifficultyName(level), level);
    }
    
    public int getCurrentDifficultyLevel(int userId) {
        return quizResultDao.getCurrentDifficultyLevel(userId);
    }
    
    public String getDifficultyName(int level) {
        return switch (level) {
            case 1 -> "Easy";
            case 2 -> "Medium";
            case 3 -> "Hard";
            default -> "Not Set";
        };
    }
    
    private int calculateNextDifficulty(int score) {
        if (score >= HARD_THRESHOLD) return 3;
        if (score >= MEDIUM_THRESHOLD) return 2;
        return 1;
    }
    
    private int determineDifficultyLevel(int userId) {
        int lastScore = quizResultDao.getLastQuizScore(userId);
        return lastScore == -1 ? 1 : calculateNextDifficulty(lastScore);
    }
}