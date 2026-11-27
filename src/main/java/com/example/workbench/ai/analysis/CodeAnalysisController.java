package com.example.workbench.ai.analysis;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class CodeAnalysisController {

    private final SpringAiCodeAnalysisGenerator generator;

    public CodeAnalysisController(
            SpringAiCodeAnalysisGenerator generator) {
        this.generator = generator;
    }

    @PostMapping
    public String analyze(@RequestBody String sourceCode) {
        return generator.analyze(sourceCode);
    }

    @PostMapping("/test")
    public String testInference(@RequestBody String sourceCode) {
        return generator.testInference(sourceCode);
    }
}
