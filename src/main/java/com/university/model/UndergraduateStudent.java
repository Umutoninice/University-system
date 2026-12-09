package com.university.model;

public class UndergraduateStudent extends Student {

    public UndergraduateStudent(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getType() { return "UNDERGRAD"; }


    @Override
    public double calculateGPA() {
        if (getGrades().isEmpty()) return 0.0;
        double total = 0;
        for (double g : getGrades()) total += g;
        return (total / getGrades().size()) / 25.0;
    }
}
