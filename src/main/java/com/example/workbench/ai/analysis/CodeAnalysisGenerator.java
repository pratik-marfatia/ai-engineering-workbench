package com.example.workbench.ai.analysis;

public interface CodeAnalysisGenerator {
//    CodeAnalysis generate(String code);
    String analyze(String code);
    String testInference(String sourceCode);
}
