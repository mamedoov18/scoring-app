package com.example.scoring.model;

import java.util.List;

public class Semester {
    private int semesterNumber;
    private List<Course> courses;

    public Semester() {}

    public int getSemesterNumber() { return semesterNumber; }
    public void setSemesterNumber(int semesterNumber) { this.semesterNumber = semesterNumber; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}
