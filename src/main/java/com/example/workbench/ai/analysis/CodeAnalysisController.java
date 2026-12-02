package com.example.workbench.ai.analysis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class CodeAnalysisController {

    @Autowired
    private CodeAnalysisService codeAnalysisService;

    private final SpringAiCodeAnalysisGenerator generator;

    public CodeAnalysisController(
            SpringAiCodeAnalysisGenerator generator) {
        this.generator = generator;
    }

    @PostMapping
    public String analyze(@RequestBody String sourceCode) {
        return codeAnalysisService.analyze(sourceCode);
    }

    @PostMapping("/test")
    public CodeAnalysis testInference(@RequestBody String sourceCode) {
        return codeAnalysisService.testInference(sourceCode);
    }
}
