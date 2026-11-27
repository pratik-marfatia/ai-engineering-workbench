package com.example.workbench.ai.analysis;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record CodeAnalysis(
    @NotBlank @Size(max = 500) String summary,
    @NotNull RiskLevel riskLevel,
    @NotNull @Size(max = 5) List<@NotBlank String> findings,
    @NotNull @Size(max = 5) List<@NotBlank String> recommendations,
    boolean requiresHumanReview
) {}
