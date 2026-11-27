package com.example.workbench.ai.analysis;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Component;

@Component
public class SpringAiCodeAnalysisGenerator {

    private final ChatClient chatClient;

    public SpringAiCodeAnalysisGenerator(
            ChatClient.Builder builder,
            ChatModel chatModel) {

        System.out.println("Configured model: "
                + chatModel.getDefaultOptions().getModel());

        this.chatClient = builder.build();
    }

    public String analyze(String sourceCode) {
        System.out.println("Inside analyze method. code: " + sourceCode);
        return chatClient.prompt()
                .user("Analyze the following code:\n" + sourceCode)
                .call()
                .content();
    }

    public String testInference(String sourceCode) {

        long start = System.currentTimeMillis();

        try {
            return chatClient.prompt()
                    .user(sourceCode)
                    .options(OpenAiChatOptions.builder()
                            .model("qwen2.5-coder:1.5b")
                            .maxTokens(100)
                            .temperature(0.2)
                            .build())
                    .call()
                    .content();
        } finally {
            System.out.println("Inference duration: "
                    + (System.currentTimeMillis() - start)
                    + " ms");
        }
    }
}