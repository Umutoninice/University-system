package com.university.model;

import java.util.HashSet;
import java.util.Set;

public class Course {
    private int id;
    private String code;
    private String title;
    private int credits;
    private String instructorName;
    private Set<Student> students = new HashSet<>();

    public Course(int id, String code, String title, int credits, String instructorName) {
        this.id = id;
        setCode(code);
        setTitle(title);
        setCredits(credits);
        this.instructorName = instructorName;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getCode() { return code; }
    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        this.code = code.trim().toUpperCase();
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        this.title = title.trim();
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits < 1 || credits > 6) {
            throw new IllegalArgumentException("Credits must be between 1 and 6.");
        }
        this.credits = credits;
    }

    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }

    public Set<Student> getStudents() { return students; }
    public void addStudent(Student student) { students.add(student); }

    @Override
    public String toString() {
        return id + " | " + code + " | " + title + " | " + credits + " credits | Instructor: "
                + (instructorName == null ? "none" : instructorName);
    }
}
