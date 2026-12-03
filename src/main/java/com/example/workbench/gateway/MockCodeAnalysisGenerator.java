package com.example.workbench.gateway;

import com.example.workbench.ai.analysis.CodeAnalysisGenerator;
import com.example.workbench.model.CodeAnalysis;
import com.example.workbench.model.RiskLevel;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("mock")
public class MockCodeAnalysisGenerator
        implements CodeAnalysisGenerator {

    @Override
    public CodeAnalysis generate(String sourceCode) {

        return new CodeAnalysis(
                "Mock code analysis response",
                RiskLevel.LOW,
                List.of("Sample finding"),
                List.of("Sample recommendation"),
                false
        );
    }
}