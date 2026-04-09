package com.gradebook.model;

public enum GradingCategory {
    HOMEWORK(20),
    QUIZZES(20),
    MIDTERM(25),
    FINAL_EXAM(35);

    private final double weight; // stored as percentage (e.g. 20 means 20%)

    GradingCategory(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }
}
