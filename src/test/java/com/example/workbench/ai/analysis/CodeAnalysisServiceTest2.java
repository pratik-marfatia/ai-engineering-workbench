package com.example.workbench.ai.analysis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.workbench.exception.ModelOutputValidationException;
import com.example.workbench.model.CodeAnalysis;
import com.example.workbench.model.RiskLevel;
import com.example.workbench.service.CodeAnalysisService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

class CodeAnalysisServiceTest2 {
    private CodeAnalysisGenerator generator;
    private ValidatorFactory validatorFactory;
    private CodeAnalysisService service;

    @BeforeEach
    void setUp() {
        generator = mock(CodeAnalysisGenerator.class);
        validatorFactory = Validation.buildDefaultValidatorFactory();
        Validator validator = validatorFactory.getValidator();
        service = new CodeAnalysisService(generator, validator, new ObjectMapper());
    }

    @AfterEach
    void tearDown() {
        validatorFactory.close();
    }

    @Test
        void analyzeReturnsNormalizedJsonForValidModelOutput() {
        when(generator.generate("source"))
            .thenReturn(new CodeAnalysis(
                "Looks good", RiskLevel.LOW, List.of(), List.of(), false));

        String result = service.analyze("source");

        assertEquals("""
                {"summary":"Looks good","riskLevel":"LOW","findings":[],"recommendations":[],"requiresHumanReview":false}
                """.trim(), result);
    }

    @Test
    void analyzeMapsGeneratorFailureToSafeException() {
        when(generator.generate("source"))
                .thenThrow(new IllegalStateException("provider details"));

        ModelOutputValidationException exception = assertThrows(
                ModelOutputValidationException.class,
                () -> service.analyze("source"));

        assertEquals("Code analysis generation failed.", exception.getMessage());
    }

    @Test
    void testInferenceRejectsBeanValidationViolations() {
        when(generator.generate("source"))
                .thenReturn(new CodeAnalysis(" ", RiskLevel.LOW, List.of(), List.of(), false));

        ModelOutputValidationException exception = assertThrows(
                ModelOutputValidationException.class,
                () -> service.testInference("source"));

        assertEquals("Generated code analysis is invalid.", exception.getMessage());
    }
}
