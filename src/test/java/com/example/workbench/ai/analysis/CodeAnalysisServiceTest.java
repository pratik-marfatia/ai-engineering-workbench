package com.example.workbench.ai.analysis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.workbench.common.exception.ModelOutputValidationException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

class CodeAnalysisServiceTest {
    private SpringAiCodeAnalysisGenerator generator;
    private ValidatorFactory validatorFactory;
    private CodeAnalysisService service;

    @BeforeEach
    void setUp() {
        generator = mock(SpringAiCodeAnalysisGenerator.class);
        validatorFactory = Validation.buildDefaultValidatorFactory();
        Validator validator = validatorFactory.getValidator();
        service = new CodeAnalysisService(generator, validator, new ObjectMapper());
    }

    @AfterEach
    void tearDown() {
        validatorFactory.close();
    }

    @Test
    void analyzeReturnsNormalizedJsonForValidModelOutput() throws Exception {
        when(generator.analyze("source"))
                .thenReturn("""
                        {"summary":"Looks good","riskLevel":"LOW","findings":[],
                        "recommendations":[],"requiresHumanReview":false}
                        """);

        String result = service.analyze("source");

        assertEquals(""" 
                {"summary":"Looks good","riskLevel":"LOW","findings":[],"recommendations":[],"requiresHumanReview":false}
                """.trim(), result);
    }

    @Test
    void analyzeMapsMalformedJsonToSafeException() {
        when(generator.analyze("source")).thenReturn("Here is the analysis.");

        ModelOutputValidationException exception = assertThrows(
                ModelOutputValidationException.class,
                () -> service.analyze("source"));

        assertEquals("Generated code analysis is invalid.", exception.getMessage());
    }

    @Test
    void testInferenceRejectsBeanValidationViolations() {
        when(generator.testInference("source"))
                .thenReturn(new CodeAnalysis(" ", RiskLevel.LOW, List.of(), List.of(), false));

        ModelOutputValidationException exception = assertThrows(
                ModelOutputValidationException.class,
                () -> service.testInference("source"));

        assertEquals("Generated code analysis is invalid.", exception.getMessage());
    }
}
