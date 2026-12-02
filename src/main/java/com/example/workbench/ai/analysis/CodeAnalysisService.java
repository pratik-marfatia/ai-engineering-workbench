package com.example.workbench.ai.analysis;

import com.example.workbench.common.exception.ModelOutputValidationException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class CodeAnalysisService {
    private final SpringAiCodeAnalysisGenerator generator;
    private final Validator validator;
    private final ObjectMapper objectMapper;

    public CodeAnalysisService(
            SpringAiCodeAnalysisGenerator generator,
            Validator validator,
            ObjectMapper objectMapper) {
        this.generator = generator;
        this.validator = validator;
        this.objectMapper = objectMapper;
    }

    public String analyze(String code) {
        try {
            CodeAnalysis analysis = objectMapper.readValue(
                    generator.analyze(code), CodeAnalysis.class);
            return objectMapper.writeValueAsString(validate(analysis));
        } catch (ModelOutputValidationException exception) {
            throw exception;
        } catch (JsonProcessingException exception) {
            throw invalidModelOutput(exception);
        } catch (RuntimeException exception) {
            throw new ModelOutputValidationException(
                    "Code analysis generation failed.", exception);
        }
    }

    public CodeAnalysis testInference(String code) {
        try {
            return validate(generator.testInference(code));
        } catch (ModelOutputValidationException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new ModelOutputValidationException(
                    "Code analysis generation failed.", exception);
        }
    }

    private CodeAnalysis validate(CodeAnalysis analysis) {
        if (analysis == null) {
            throw invalidModelOutput(null);
        }

        Set<ConstraintViolation<CodeAnalysis>> violations = validator.validate(analysis);
        if (!violations.isEmpty()) {
            throw invalidModelOutput(null);
        }

        return analysis;
    }

    private ModelOutputValidationException invalidModelOutput(Throwable cause) {
        return new ModelOutputValidationException(
                "Generated code analysis is invalid.", cause);
    }
}
