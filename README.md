# Week 2 — Typed AI Code Analysis Starter

A deliberately incomplete Spring Boot starter for implementing structured LLM output, validation, an AI gateway, testing and prompt versioning.

## Requirements
- Java 21+
- Maven 3.9+
- A supported Spring AI chat model configured in your environment

## Start
1. Open this folder in VS Code / IntelliJ.
2. Review `pom.xml` and configure a Spring AI provider dependency and credentials compatible with your environment. This starter deliberately does not assume Azure or OpenAI credentials.
3. Implement the TODOs in `CodeAnalysisService` and `SpringAiCodeAnalysisGenerator`.
4. Run `mvn test` (tests are placeholders initially).
5. Implement `POST /api/ai/analyze` and add MockMvc tests.

The initial code compiles without any AI provider; the gateway intentionally throws `UnsupportedOperationException` until implemented. Do not expose this endpoint publicly until it has authentication, quotas and safe error handling.

## Suggested sequence
- DTO validation and error handling
- Prompt loading and Spring AI ChatClient integration
- Model-output validation
- Mockito unit tests and MockMvc tests
- Small evaluation dataset and prompt version tracking

See `docs/ASSIGNMENT.md` for acceptance criteria.
