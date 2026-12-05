package com.example.workbench.ai.analysis;
import com.example.workbench.model.CodeAnalysis;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!mock")
public class SpringAiCodeAnalysisGenerator
        implements CodeAnalysisGenerator {

    @Value("${spring.ai.openai.chat.options.model}")
    private String model;

    @Value("${spring.ai.openai.chat.options.max-tokens}")
    private int maxTokens;

    @Value("${spring.ai.openai.chat.options.temperature}")
    private double temperature;

    private final ChatClient chatClient;

    public SpringAiCodeAnalysisGenerator(
            ChatClient.Builder builder,
            ChatModel chatModel) {

        System.out.println("Configured model: "
                + chatModel.getDefaultOptions().getModel());

        this.chatClient = builder.build();
    }

    @Override
    public CodeAnalysis generate(String sourceCode) {
                return testInference(sourceCode);
    }

    public String analyze(String sourceCode) {
        System.out.println("Inside analyze method. code: " + sourceCode);

        long start = System.currentTimeMillis();

        try {
            return chatClient.prompt()
                    .system("""
                            You are a senior software code reviewer.
                            Analyze the supplied source code.

                            Rules:
                            - Do not invent business requirements.
                            - Identify issues supported by the source code.
                            - Distinguish assumptions from facts.
                            - Keep findings and recommendations concise.
                            - Return no more than 3 findings.
                            - Return no more than 3 recommendations.
                            - Return exactly one valid JSON object, with no prose,
                              Markdown, or code fences.
                            - Use this schema: {"summary":"...","riskLevel":"LOW|MEDIUM|HIGH",
                              "findings":["..."],"recommendations":["..."],
                              "requiresHumanReview":false}.
                            """)
                    .user("Analyze this source code:\n" + sourceCode)
//                    .options(OpenAiChatOptions.builder()
//                            .model("qwen2.5-coder:1.5b")
//                            .maxTokens(400)
//                            .temperature(0.2)
//                            .build())
                    .call()
                    .content();
//                    .entity(CodeAnalysis.class);
        } finally {
            System.out.println("analyze() method: Inference duration: "
                    + (System.currentTimeMillis() - start)
                    + " ms");
        }

    }

    public CodeAnalysis testInference(String sourceCode) {
        System.out.println("Inside testInterferene() method.");
        long start = System.currentTimeMillis();

        try {
            return chatClient.prompt()
                    .system("""
                            You are a senior software code reviewer.
                            Analyze the supplied source code.

                            Rules:
                            - Do not invent business requirements.
                            - Identify issues supported by the source code.
                            - Distinguish assumptions from facts.
                            - Keep findings and recommendations concise.
                            - Return no more than 3 findings.
                            - Return no more than 3 recommendations.
                            - Return exactly one valid JSON object, with no prose,
                              Markdown, or code fences.
                            - Use this schema: {"summary":"...","riskLevel":"LOW|MEDIUM|HIGH",
                              "findings":["..."],"recommendations":["..."],
                              "requiresHumanReview":false}.
                            """)
                    .user("Analyze this source code:\n" + sourceCode)
                    .options(OpenAiChatOptions.builder()
                                    .model(model)
                                    .maxTokens(maxTokens)
                                    .temperature(temperature)
                            .build())
                    .call()
//                    .content();
                    .entity(CodeAnalysis.class);
        } finally {
            System.out.println("Test() Method: Inference duration: "
                    + (System.currentTimeMillis() - start)
                    + " ms");
        }
    }
}