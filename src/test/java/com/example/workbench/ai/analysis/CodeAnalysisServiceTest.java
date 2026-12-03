package com.example.workbench.ai.analysis;

import com.example.workbench.model.CodeAnalysis;
import com.example.workbench.model.RiskLevel;
import com.example.workbench.service.CodeAnalysisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CodeAnalysisServiceTest {

    @Mock
    private CodeAnalysisGenerator generator;

    @InjectMocks
    private CodeAnalysisService service;

    @Test
    void shouldReturnGeneratedAnalysis() {

        String sourceCode =
                "function calculate(x) { return x * 2; }";

        CodeAnalysis expected = new CodeAnalysis(
                "Doubles the input",
                RiskLevel.LOW,
                List.of(),
                List.of(),
                false
        );

        when(generator.generate(sourceCode)).thenReturn(expected);

        CodeAnalysis actual = service.testInference(sourceCode);

        assertEquals(expected, actual);
        verify(generator).generate(sourceCode);
    }

    @Test
    void shouldRejectEmptySourceCode() {

        assertThrows(IllegalArgumentException.class, () -> service.analyze(""));
        verifyNoInteractions(generator);
    }
}
