package com.example.workbench.ai.analysis;

import com.example.workbench.model.CodeAnalysis;

public interface CodeAnalysisGenerator {

    CodeAnalysis generate(String sourceCode);

}