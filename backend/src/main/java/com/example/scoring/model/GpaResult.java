package com.example.scoring.model;

import java.util.List;
import java.util.Map;

public class GpaResult {
    private Map<Integer, Double> semesterGpas;
    private double overallGpa;

    public GpaResult() {}

    public GpaResult(Map<Integer, Double> semesterGpas, double overallGpa) {
        this.semesterGpas = semesterGpas;
        this.overallGpa = overallGpa;
    }

    public Map<Integer, Double> getSemesterGpas() { return semesterGpas; }
    public void setSemesterGpas(Map<Integer, Double> semesterGpas) { this.semesterGpas = semesterGpas; }

    public double getOverallGpa() { return overallGpa; }
    public void setOverallGpa(double overallGpa) { this.overallGpa = overallGpa; }
}
