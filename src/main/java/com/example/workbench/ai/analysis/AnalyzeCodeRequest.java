package com.example.workbench.ai.analysis;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnalyzeCodeRequest(@NotBlank @Size(max = 12000) String code) {}
