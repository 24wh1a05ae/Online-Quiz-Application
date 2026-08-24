package com.quiz.model;

public class Result {

    private int userId;
    private int score;
    private int totalQuestions;
    private double percentage;

    public Result(int userId, int score,
                  int totalQuestions, double percentage) {

        this.userId = userId;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.percentage = percentage;
    }

    public int getUserId() {
        return userId;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public double getPercentage() {
        return percentage;
    }
}