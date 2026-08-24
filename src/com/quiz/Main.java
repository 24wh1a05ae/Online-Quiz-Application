package com.quiz;

import java.util.Scanner;
import java.util.List;

import com.quiz.dao.UserDAO;
import com.quiz.dao.QuestionDAO;
import com.quiz.dao.ResultDAO;

import com.quiz.model.User;
import com.quiz.model.Question;
import com.quiz.model.Result;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        QuestionDAO questionDAO = new QuestionDAO();
        ResultDAO resultDAO = new ResultDAO();

        boolean running = true;

        while (running) {

            System.out.println("\n===== ONLINE QUIZ APPLICATION =====");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // =========================
                // REGISTER
                // =========================

                case 1:

                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    User user = new User(username, password);

                    boolean registered =
                            userDAO.registerUser(user);

                    if (registered) {

                        System.out.println(
                                "User registered successfully!"
                        );

                    } else {

                        System.out.println(
                                "Registration failed!"
                        );
                    }

                    break;


                // =========================
                // LOGIN
                // =========================

                case 2:

                    System.out.print("Enter username: ");
                    String loginUsername = scanner.nextLine();

                    System.out.print("Enter password: ");
                    String loginPassword = scanner.nextLine();

                    User loggedInUser =
                            userDAO.loginUser(
                                    loginUsername,
                                    loginPassword
                            );

                    if (loggedInUser != null) {

                        System.out.println(
                                "Login successful!"
                        );

                        System.out.println(
                                "Welcome, " +
                                loggedInUser.getUsername() +
                                "!"
                        );

                        boolean loggedIn = true;

                        while (loggedIn) {

                            System.out.println(
                                    "\n===== USER MENU ====="
                            );

                            System.out.println("1. Start Quiz");
                            System.out.println("2. View Quiz History");
                            System.out.println("3. Logout");

                            System.out.print(
                                    "Enter your choice: "
                            );

                            int userChoice =
                                    scanner.nextInt();

                            scanner.nextLine();

                            switch (userChoice) {

                                // =========================
                                // START QUIZ
                                // =========================

                                case 1:

                                    List<Question> questions =
                                            questionDAO.getAllQuestions();

                                    if (questions.isEmpty()) {

                                        System.out.println(
                                                "No questions available!"
                                        );

                                    } else {

                                        int score = 0;

                                        System.out.println(
                                                "\n===== QUIZ STARTED ====="
                                        );

                                        // -------------------------
                                        // DISPLAY QUESTIONS
                                        // -------------------------

                                        for (int i = 0;
                                             i < questions.size();
                                             i++) {

                                            Question question =
                                                    questions.get(i);

                                            System.out.println(
                                                    "\nQuestion " +
                                                    (i + 1) +
                                                    " of " +
                                                    questions.size()
                                            );

                                            System.out.println(
                                                    question.getQuestionText()
                                            );

                                            System.out.println(
                                                    "A. " +
                                                    question.getOptionA()
                                            );

                                            System.out.println(
                                                    "B. " +
                                                    question.getOptionB()
                                            );

                                            System.out.println(
                                                    "C. " +
                                                    question.getOptionC()
                                            );

                                            System.out.println(
                                                    "D. " +
                                                    question.getOptionD()
                                            );

                                            System.out.print(
                                                    "Enter your answer: "
                                            );

                                            String answer =
                                                    scanner.nextLine()
                                                            .toUpperCase();

                                            // -------------------------
                                            // CHECK ANSWER
                                            // -------------------------

                                            if (answer.equals(
                                                    String.valueOf(
                                                            question.getCorrectAnswer()
                                                    )
                                            )) {

                                                System.out.println(
                                                        "Correct!"
                                                );

                                                score++;

                                            } else {

                                                System.out.println(
                                                        "Incorrect!"
                                                );

                                                System.out.println(
                                                        "Correct answer: " +
                                                        question.getCorrectAnswer()
                                                );
                                            }
                                        }

                                        // =========================
                                        // QUIZ RESULT
                                        // =========================

                                        System.out.println(
                                                "\n===== QUIZ RESULT ====="
                                        );

                                        System.out.println(
                                                "Total Questions: " +
                                                questions.size()
                                        );

                                        System.out.println(
                                                "Correct Answers: " +
                                                score
                                        );

                                        int incorrect =
                                                questions.size() - score;

                                        System.out.println(
                                                "Incorrect Answers: " +
                                                incorrect
                                        );

                                        System.out.println(
                                                "Score: " +
                                                score +
                                                " / " +
                                                questions.size()
                                        );

                                        double percentage =
                                                ((double) score /
                                                questions.size()) * 100;

                                        System.out.println(
                                                "Percentage: " +
                                                percentage +
                                                "%"
                                        );

                                        if (percentage >= 50) {

                                            System.out.println(
                                                    "Result: PASS"
                                            );

                                        } else {

                                            System.out.println(
                                                    "Result: FAIL"
                                            );
                                        }

                                        // =========================
                                        // SAVE RESULT TO DATABASE
                                        // =========================

                                        Result result =
                                                new Result(
                                                        loggedInUser.getUserId(),
                                                        score,
                                                        questions.size(),
                                                        percentage
                                                );

                                        boolean saved =
                                                resultDAO.saveResult(
                                                        result
                                                );

                                        if (saved) {

                                            System.out.println(
                                                    "Result saved successfully!"
                                            );

                                        } else {

                                            System.out.println(
                                                    "Failed to save result!"
                                            );
                                        }
                                    }

                                    break;


                                // =========================
                                // QUIZ HISTORY
                                // =========================

                                case 2:

                                    System.out.println(
                                            "Quiz history will be added later."
                                    );

                                    break;


                                // =========================
                                // LOGOUT
                                // =========================

                                case 3:

                                    System.out.println(
                                            "Logged out successfully!"
                                    );

                                    loggedIn = false;

                                    break;


                                default:

                                    System.out.println(
                                            "Invalid choice!"
                                    );
                            }
                        }

                    } else {

                        System.out.println(
                                "Invalid username or password!"
                        );
                    }

                    break;


                // =========================
                // EXIT
                // =========================

                case 3:

                    System.out.println(
                            "Thank you for using Online Quiz Application!"
                    );

                    running = false;

                    break;


                default:

                    System.out.println(
                            "Invalid choice!"
                    );
            }
        }

        scanner.close();
    }
}