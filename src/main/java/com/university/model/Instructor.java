package com.university.model;

import java.util.ArrayList;
import java.util.List;

public class Instructor extends Person {
    private String department;
    private List<Course> courses = new ArrayList<>();

    public Instructor(int id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<Course> getCourses() { return courses; }
    public void addCourse(Course course) { courses.add(course); }

    @Override
    public String toString() {
        return super.toString() + " | " + department;
    }
}
