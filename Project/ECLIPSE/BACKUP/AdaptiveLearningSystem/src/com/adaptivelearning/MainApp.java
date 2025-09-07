package com.adaptivelearning;

import com.adaptivelearning.model.User;
import com.adaptivelearning.service.AuthService;
import com.adaptivelearning.service.QuizService;
import java.util.Scanner;

public class MainApp {
    private static AuthService authService = new AuthService();
    private static QuizService quizService = new QuizService();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    
    public static void main(String[] args) {
        while (true) {
            if (currentUser == null) showAuthMenu();
            else showMainMenu();
        }
    }
    private static void viewProgress() {
        System.out.println("\n=== Your Progress ===");
        
        // 1. Show current difficulty
        System.out.println(
            quizService.getCurrentDifficultyStatus(currentUser.getUserId())
        );
        
        // 2. Add more stats (example placeholders)
        System.out.println("Last Quiz Score: 80%");       // Will implement DB query later
        System.out.println("Total Quizzes Taken: 5");     // Will implement DB query later
        System.out.println("Average Score: 75%");         // Will implement DB query later
        
        // 3. Pause for user to read
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine(); 
    }
    private static void showAuthMenu() {
        System.out.println("\nAdaptive Learning System");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1 -> register();
            case 2 -> login();
            case 3 -> System.exit(0);
            default -> System.out.println("Invalid choice!");
        }
    }
    
    private static void register() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        User newUser = new User(username, password, email);
        if (authService.register(newUser)) {
            System.out.println("Registration successful!");
        } else {
            System.out.println("Registration failed. Username or email might be taken.");
        }
    }
    
    private static void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        currentUser = authService.login(username, password);
        if (currentUser != null) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Adaptive Learning System ===");
        System.out.println(quizService.getCurrentDifficultyStatus(currentUser.getUserId()));
        System.out.println("\n1. Take Quiz");
        System.out.println("2. View Progress");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        switch (choice) {
            case 1 -> quizService.takeQuiz(currentUser.getUserId());
            case 2 -> viewProgress();
            case 3 -> { 
                currentUser = null;
                System.out.println("Logged out successfully.");
            }
            default -> System.out.println("Invalid choice!");
        }
    }
}