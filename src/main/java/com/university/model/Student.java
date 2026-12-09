package com.university.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Student extends Person {
    private List<Double> grades = new ArrayList<>();

    public Student(int id, String name, String email) {
        super(id, name, email);
    }

    public List<Double> getGrades() { return grades; }
    public void addGrade(double grade) { grades.add(grade); }

    public abstract String getType();
    public abstract double calculateGPA();

    @Override
    public String toString() {
        return super.toString() + " | " + getType() + " | GPA " + String.format("%.2f", calculateGPA());
    }
}
