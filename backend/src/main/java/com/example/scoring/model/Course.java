package com.example.scoring.model;

public class Course {
    private String name;
    private double grade;
    private int credit;

    public Course() {}

    public Course(String name, double grade, int credit) {
        this.name = name;
        this.grade = grade;
        this.credit = credit;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    public int getCredit() { return credit; }
    public void setCredit(int credit) { this.credit = credit; }
}
