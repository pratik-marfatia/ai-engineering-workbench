package com.example.workbench.controller;

import com.example.workbench.service.CodeAnalysisService;
import com.example.workbench.model.CodeAnalysis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class CodeAnalysisController {

    @Autowired
    private CodeAnalysisService codeAnalysisService;

    @PostMapping
    public String analyze(@RequestBody String sourceCode) {
        System.out.println("inside analyze() method.");
        return codeAnalysisService.analyze(sourceCode);
    }

    @PostMapping("/test")
    public CodeAnalysis testInference(@RequestBody String sourceCode) {
        System.out.println("Inside test method.");
        return codeAnalysisService.testInference(sourceCode);
    }
}
