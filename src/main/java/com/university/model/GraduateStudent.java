package com.university.model;

public class GraduateStudent extends Student {

    public GraduateStudent(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getType() { return "GRAD"; }


    @Override
    public double calculateGPA() {
        if (getGrades().isEmpty()) return 0.0;
        double total = 0;
        for (double g : getGrades()) {
            if (g >= 70) total += g;
        }
        return (total / getGrades().size()) / 25.0;
    }
}
