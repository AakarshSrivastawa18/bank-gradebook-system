package com.gradebook.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Course {
    private String courseName;
    private int creditHours;
    private Map<GradingCategory, Double> categoryWeights; // category -> weight (percentage)
    private List<Assignment> assignments;

    public Course(String courseName, int creditHours) {
        this.courseName = courseName;
        this.creditHours = creditHours;
        this.assignments = new ArrayList<>();

        // Default weights as specified
        this.categoryWeights = new HashMap<>();
        categoryWeights.put(GradingCategory.HOMEWORK, 20.0);
        categoryWeights.put(GradingCategory.QUIZZES, 20.0);
        categoryWeights.put(GradingCategory.MIDTERM, 25.0);
        categoryWeights.put(GradingCategory.FINAL_EXAM, 35.0);
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public Map<GradingCategory, Double> getCategoryWeights() {
        return categoryWeights;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
    }

    /**
     * Returns the average percentage score for all assignments in the given category.
     * Each assignment's percentage = (pointsEarned / pointsPossible) * 100.
     * The category average is the mean of those percentages.
     * Returns -1 if there are no assignments in the category.
     */
    public double getCategoryAverage(GradingCategory category) {
        List<Assignment> catAssignments = new ArrayList<>();
        for (Assignment a : assignments) {
            if (a.getCategory() == category) {
                catAssignments.add(a);
            }
        }

        if (catAssignments.isEmpty()) {
            return -1; // no assignments in this category
        }

        double total = 0;
        for (Assignment a : catAssignments) {
            total += a.getPercentageScore();
        }
        return total / catAssignments.size();
    }

    /**
     * Calculates the final course grade as the weighted sum of category averages.
     * Categories with no assignments are excluded, and remaining weights are
     * redistributed proportionally.
     */
    public double calculateCourseGrade() {
        double weightedSum = 0;
        double totalActiveWeight = 0;

        for (Map.Entry<GradingCategory, Double> entry : categoryWeights.entrySet()) {
            GradingCategory cat = entry.getKey();
            double weight = entry.getValue();
            double avg = getCategoryAverage(cat);

            if (avg >= 0) { // category has assignments
                weightedSum += avg * weight;
                totalActiveWeight += weight;
            }
        }

        if (totalActiveWeight == 0) {
            return 0; // no assignments at all
        }

        // Redistribute weights proportionally
        return weightedSum / totalActiveWeight * 100.0 / 100.0;
    }

    /**
     * Returns the letter grade for the given numeric grade.
     */
    public static String getLetterGrade(double grade) {
        if (grade >= 90) return "A";
        if (grade >= 80) return "B";
        if (grade >= 70) return "C";
        if (grade >= 60) return "D";
        return "F";
    }

    /**
     * Returns the GPA points for the given letter grade.
     */
    public static double getGpaPoints(String letterGrade) {
        switch (letterGrade) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default:  return 0.0;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (%d credit hours)", courseName, creditHours);
    }
}
