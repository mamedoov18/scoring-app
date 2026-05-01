package com.example.scoring.controller;

import com.example.scoring.model.GpaResult;
import com.example.scoring.model.Semester;
import com.example.scoring.service.GpaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GpaController {

    private final GpaService gpaService;

    public GpaController(GpaService gpaService) {
        this.gpaService = gpaService;
    }

    @PostMapping("/calculate")
    public GpaResult calculate(@RequestBody List<Semester> semesters) {
        return gpaService.calculate(semesters);
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
