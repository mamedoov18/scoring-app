package com.example.scoring.service;

import com.example.scoring.model.Course;
import com.example.scoring.model.GpaResult;
import com.example.scoring.model.Semester;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class GpaService {

    public GpaResult calculate(List<Semester> semesters) {
        Map<Integer, Double> semesterGpas = new LinkedHashMap<>();
        double totalWeighted = 0;
        int totalCredits = 0;

        for (Semester semester : semesters) {
            double semWeighted = 0;
            int semCredits = 0;

            for (Course course : semester.getCourses()) {
                semWeighted += course.getGrade() * course.getCredit();
                semCredits += course.getCredit();
            }

            double semGpa = semCredits > 0 ? semWeighted / semCredits : 0;
            semGpa = Math.round(semGpa * 100.0) / 100.0;
            semesterGpas.put(semester.getSemesterNumber(), semGpa);

            totalWeighted += semWeighted;
            totalCredits += semCredits;
        }

        double overallGpa = totalCredits > 0 ? totalWeighted / totalCredits : 0;
        overallGpa = Math.round(overallGpa * 100.0) / 100.0;

        return new GpaResult(semesterGpas, overallGpa);
    }
}
