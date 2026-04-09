package com.gradebook;

import com.gradebook.model.Assignment;
import com.gradebook.model.GradingCategory;
import com.gradebook.service.GradeBook;

public class GradeBookDemo {

    public static void main(String[] args) {

        GradeBook gradeBook = new GradeBook();

        // ──────────────────────────────────────────────────────────────
        //  Add 3 students
        // ──────────────────────────────────────────────────────────────
        gradeBook.addStudent("S001", "Aakarsh");
        gradeBook.addStudent("S002", "Amit");
        gradeBook.addStudent("S003", "Mona");

        System.out.println();

        // ──────────────────────────────────────────────────────────────
        //  Enroll students in courses
        // ──────────────────────────────────────────────────────────────

        // Aakarsh – 3 courses
        gradeBook.enrollInCourse("S001", "Computer Science 101", 4);
        gradeBook.enrollInCourse("S001", "Mathematics 201", 3);
        gradeBook.enrollInCourse("S001", "English 101", 3);

        // Amit – 2 courses
        gradeBook.enrollInCourse("S002", "Computer Science 101", 4);
        gradeBook.enrollInCourse("S002", "Physics 201", 4);

        // Mona – 3 courses
        gradeBook.enrollInCourse("S003", "Mathematics 201", 3);
        gradeBook.enrollInCourse("S003", "English 101", 3);
        gradeBook.enrollInCourse("S003", "Physics 201", 4);

        System.out.println();

        // ──────────────────────────────────────────────────────────────
        //  Add assignments — Aakarsh (S001)
        // ──────────────────────────────────────────────────────────────

        // CS 101
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("HW 1", 85, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("HW 2", 90, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("Quiz 1", 18, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("Quiz 2", 15, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("Midterm Exam", 88, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S001", "Computer Science 101",
                new Assignment("Final Exam", 92, 100, GradingCategory.FINAL_EXAM));

        // Math 201
        gradeBook.addAssignment("S001", "Mathematics 201",
                new Assignment("HW 1", 70, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "Mathematics 201",
                new Assignment("HW 2", 80, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "Mathematics 201",
                new Assignment("Quiz 1", 14, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S001", "Mathematics 201",
                new Assignment("Midterm Exam", 78, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S001", "Mathematics 201",
                new Assignment("Final Exam", 82, 100, GradingCategory.FINAL_EXAM));

        // English 101
        gradeBook.addAssignment("S001", "English 101",
                new Assignment("Essay 1", 92, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "English 101",
                new Assignment("Essay 2", 95, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S001", "English 101",
                new Assignment("Quiz 1", 19, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S001", "English 101",
                new Assignment("Midterm Exam", 90, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S001", "English 101",
                new Assignment("Final Exam", 88, 100, GradingCategory.FINAL_EXAM));

        // ──────────────────────────────────────────────────────────────
        //  Add assignments — Amit (S002)
        // ──────────────────────────────────────────────────────────────

        // CS 101
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("HW 1", 60, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("HW 2", 55, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("Quiz 1", 12, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("Quiz 2", 10, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("Midterm Exam", 65, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S002", "Computer Science 101",
                new Assignment("Final Exam", 70, 100, GradingCategory.FINAL_EXAM));

        // Physics 201
        gradeBook.addAssignment("S002", "Physics 201",
                new Assignment("HW 1", 78, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S002", "Physics 201",
                new Assignment("HW 2", 82, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S002", "Physics 201",
                new Assignment("Quiz 1", 16, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S002", "Physics 201",
                new Assignment("Midterm Exam", 75, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S002", "Physics 201",
                new Assignment("Final Exam", 80, 100, GradingCategory.FINAL_EXAM));

        // ──────────────────────────────────────────────────────────────
        //  Add assignments — Mona (S003)
        // ──────────────────────────────────────────────────────────────

        // Math 201
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("HW 1", 98, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("HW 2", 95, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("Quiz 1", 20, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("Quiz 2", 19, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("Midterm Exam", 94, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S003", "Mathematics 201",
                new Assignment("Final Exam", 97, 100, GradingCategory.FINAL_EXAM));

        // English 101
        gradeBook.addAssignment("S003", "English 101",
                new Assignment("Essay 1", 88, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "English 101",
                new Assignment("Essay 2", 84, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "English 101",
                new Assignment("Quiz 1", 17, 20, GradingCategory.QUIZZES));
        gradeBook.addAssignment("S003", "English 101",
                new Assignment("Midterm Exam", 82, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S003", "English 101",
                new Assignment("Final Exam", 79, 100, GradingCategory.FINAL_EXAM));

        // Physics 201 (Mona has NO quizzes here — edge case: category excluded)
        gradeBook.addAssignment("S003", "Physics 201",
                new Assignment("HW 1", 45, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "Physics 201",
                new Assignment("HW 2", 50, 100, GradingCategory.HOMEWORK));
        gradeBook.addAssignment("S003", "Physics 201",
                new Assignment("Midterm Exam", 55, 100, GradingCategory.MIDTERM));
        gradeBook.addAssignment("S003", "Physics 201",
                new Assignment("Final Exam", 60, 100, GradingCategory.FINAL_EXAM));

        // ──────────────────────────────────────────────────────────────
        //  Demo: Category Averages
        // ──────────────────────────────────────────────────────────────
        System.out.println("\n====== CATEGORY AVERAGES (sample) ======");

        System.out.printf("  Aakarsh — CS101 HOMEWORK avg: %.2f%%\n",
                gradeBook.getCategoryAverage("S001", "Computer Science 101", GradingCategory.HOMEWORK));
        System.out.printf("  Aakarsh — CS101 QUIZZES  avg: %.2f%%\n",
                gradeBook.getCategoryAverage("S001", "Computer Science 101", GradingCategory.QUIZZES));
        System.out.printf("  Amit   — Physics MIDTERM avg: %.2f%%\n",
                gradeBook.getCategoryAverage("S002", "Physics 201", GradingCategory.MIDTERM));
        System.out.printf("  Mona — Physics QUIZZES avg: %.2f%% (no assignments — edge case)\n",
                gradeBook.getCategoryAverage("S003", "Physics 201", GradingCategory.QUIZZES));

        // ──────────────────────────────────────────────────────────────
        //  Demo: Course Grades
        // ──────────────────────────────────────────────────────────────
        System.out.println("\n====== COURSE GRADES ======");

        System.out.println("  Aakarsh — CS101      : " + gradeBook.getCourseGrade("S001", "Computer Science 101"));
        System.out.println("  Aakarsh — Math 201   : " + gradeBook.getCourseGrade("S001", "Mathematics 201"));
        System.out.println("  Aakarsh — English 101: " + gradeBook.getCourseGrade("S001", "English 101"));
        System.out.println("  Amit   — CS101      : " + gradeBook.getCourseGrade("S002", "Computer Science 101"));
        System.out.println("  Amit   — Physics 201: " + gradeBook.getCourseGrade("S002", "Physics 201"));
        System.out.println("  Mona — Math 201   : " + gradeBook.getCourseGrade("S003", "Mathematics 201"));
        System.out.println("  Mona — English 101: " + gradeBook.getCourseGrade("S003", "English 101"));
        System.out.println("  Mona — Physics 201: " + gradeBook.getCourseGrade("S003", "Physics 201"));

        // ──────────────────────────────────────────────────────────────
        //  Demo: GPA
        // ──────────────────────────────────────────────────────────────
        System.out.println("\n====== CUMULATIVE GPA ======");
        System.out.printf("  Aakarsh : %.2f\n", gradeBook.calculateGPA("S001"));
        System.out.printf("  Amit   : %.2f\n", gradeBook.calculateGPA("S002"));
        System.out.printf("  Mona : %.2f\n", gradeBook.calculateGPA("S003"));

        // ──────────────────────────────────────────────────────────────
        //  Demo: Full Transcripts
        // ──────────────────────────────────────────────────────────────
        System.out.println(gradeBook.generateTranscript("S001"));
        System.out.println(gradeBook.generateTranscript("S002"));
        System.out.println(gradeBook.generateTranscript("S003"));
    }
}
