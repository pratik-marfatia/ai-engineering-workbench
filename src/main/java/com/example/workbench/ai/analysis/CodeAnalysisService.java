package com.example.workbench.ai.analysis;

import org.springframework.stereotype.Service;

@Service
public class CodeAnalysisService {
    private final SpringAiCodeAnalysisGenerator generator;

    public CodeAnalysisService(SpringAiCodeAnalysisGenerator generator) {
        this.generator = generator;
    }

    public String analyze(String code) {
        // TODO: validate generated response with jakarta.validation.Validator.
        // TODO: enforce domain constraints and convert failures into safe exceptions.
        return generator.analyze(code);
    }
}
