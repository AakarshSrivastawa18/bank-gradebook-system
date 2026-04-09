package com.gradebook.service;

import com.gradebook.model.Assignment;
import com.gradebook.model.Course;
import com.gradebook.model.GradingCategory;
import com.gradebook.model.Student;

import java.util.HashMap;
import java.util.Map;

public class GradeBook {
    private Map<String, Student> students; // studentId -> Student

    public GradeBook() {
        this.students = new HashMap<>();
    }

    // ─── Core Operations ─────────────────────────────────────────────

    /** Adds a new student to the gradebook. */
    public void addStudent(String studentId, String name) {
        if (students.containsKey(studentId)) {
            System.out.println("Student with ID " + studentId + " already exists.");
            return;
        }
        students.put(studentId, new Student(studentId, name));
        System.out.println("Added student: " + name + " (ID: " + studentId + ")");
    }

    /** Enrolls a student in a new course. */
    public void enrollInCourse(String studentId, String courseName, int creditHours) {
        Student student = findStudent(studentId);
        if (student == null) return;

        if (student.getCourse(courseName) != null) {
            System.out.println(student.getName() + " is already enrolled in " + courseName);
            return;
        }

        Course course = new Course(courseName, creditHours);
        student.enrollInCourse(course);
        System.out.println(student.getName() + " enrolled in " + courseName + " (" + creditHours + " credits)");
    }

    /** Adds an assignment to a student's course. */
    public void addAssignment(String studentId, String courseName, Assignment assignment) {
        Student student = findStudent(studentId);
        if (student == null) return;

        Course course = student.getCourse(courseName);
        if (course == null) {
            System.out.println(student.getName() + " is not enrolled in " + courseName);
            return;
        }

        course.addAssignment(assignment);
        System.out.println("  Added assignment: " + assignment.getName()
                + " [" + assignment.getCategory() + "] -> "
                + assignment.getPointsEarned() + "/" + assignment.getPointsPossible()
                + " to " + courseName + " for " + student.getName());
    }

    // ─── Queries ─────────────────────────────────────────────────────

    /** Returns the average percentage for a category in a student's course. */
    public double getCategoryAverage(String studentId, String courseName, GradingCategory category) {
        Student student = findStudent(studentId);
        if (student == null) return 0;

        Course course = student.getCourse(courseName);
        if (course == null) {
            System.out.println(student.getName() + " is not enrolled in " + courseName);
            return 0;
        }

        double avg = course.getCategoryAverage(category);
        if (avg < 0) {
            System.out.println("  No assignments in " + category + " for " + courseName);
            return 0; // missing assignments scored as zero
        }
        return avg;
    }

    /** Returns the overall course grade (percentage) and letter grade. */
    public String getCourseGrade(String studentId, String courseName) {
        Student student = findStudent(studentId);
        if (student == null) return "N/A";

        Course course = student.getCourse(courseName);
        if (course == null) {
            return "N/A — not enrolled";
        }

        double grade = course.calculateCourseGrade();
        String letter = Course.getLetterGrade(grade);
        return String.format("%.2f%% (%s)", grade, letter);
    }

    /** Calculates the cumulative GPA weighted by credit hours. */
    public double calculateGPA(String studentId) {
        Student student = findStudent(studentId);
        if (student == null) return 0.0;

        double totalQualityPoints = 0;
        int totalCredits = 0;

        for (Course course : student.getCourses()) {
            double grade = course.calculateCourseGrade();
            String letter = Course.getLetterGrade(grade);
            double gpaPoints = Course.getGpaPoints(letter);

            totalQualityPoints += gpaPoints * course.getCreditHours();
            totalCredits += course.getCreditHours();
        }

        if (totalCredits == 0) return 0.0;
        return totalQualityPoints / totalCredits;
    }

    /** Generates a formatted transcript for the student. */
    public String generateTranscript(String studentId) {
        Student student = findStudent(studentId);
        if (student == null) return "Student not found.";

        StringBuilder sb = new StringBuilder();
        String line = "═".repeat(70);
        String thinLine = "─".repeat(70);

        sb.append("\n").append(line).append("\n");
        sb.append(String.format("  TRANSCRIPT — %s (ID: %s)\n", student.getName(), student.getStudentId()));
        sb.append(line).append("\n\n");

        for (Course course : student.getCourses()) {
            sb.append(String.format("  Course : %s (%d credit hours)\n", course.getCourseName(), course.getCreditHours()));
            sb.append("  ").append(thinLine).append("\n");

            // Print category averages
            for (GradingCategory cat : GradingCategory.values()) {
                double avg = course.getCategoryAverage(cat);
                String avgStr = avg < 0 ? "N/A (no assignments)" : String.format("%.2f%%", avg);
                sb.append(String.format("    %-12s (weight %2.0f%%): %s\n",
                        cat.name(), cat.getWeight(), avgStr));
            }

            double courseGrade = course.calculateCourseGrade();
            String letterGrade = Course.getLetterGrade(courseGrade);
            double gpa = Course.getGpaPoints(letterGrade);

            sb.append(String.format("\n    Course Grade : %.2f%% (%s) — GPA Points: %.1f\n", courseGrade, letterGrade, gpa));
            sb.append("\n");
        }

        double cumulativeGPA = calculateGPA(studentId);
        sb.append(thinLine).append("\n");
        sb.append(String.format("  Cumulative GPA : %.2f\n", cumulativeGPA));
        sb.append(line).append("\n");

        return sb.toString();
    }

    // ─── Helper ──────────────────────────────────────────────────────

    private Student findStudent(String studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
        }
        return student;
    }
}
