package com.gradebook.model;

public class Assignment {
    private String name;
    private double pointsEarned;
    private double pointsPossible;
    private GradingCategory category;

    public Assignment(String name, double pointsEarned, double pointsPossible, GradingCategory category) {
        if (pointsPossible <= 0) {
            throw new IllegalArgumentException("Points possible must be greater than zero.");
        }
        if (pointsEarned < 0) {
            throw new IllegalArgumentException("Points earned cannot be negative.");
        }
        this.name = name;
        this.pointsEarned = pointsEarned;
        this.pointsPossible = pointsPossible;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPointsEarned() {
        return pointsEarned;
    }

    public double getPointsPossible() {
        return pointsPossible;
    }

    public GradingCategory getCategory() {
        return category;
    }

    /** Returns the percentage score for this single assignment (0–100). */
    public double getPercentageScore() {
        return (pointsEarned / pointsPossible) * 100.0;
    }

    @Override
    public String toString() {
        return String.format("%-25s | Category: %-10s | Score: %.1f/%.1f (%.1f%%)",
                name, category, pointsEarned, pointsPossible, getPercentageScore());
    }
}
