# Week 2 assignment and acceptance criteria

## Tasks
- [ ] Configure a supported Spring AI chat model and dependency versions.
- [ ] Load `code-analysis-v1.md` as a versioned prompt.
- [ ] Implement structured `CodeAnalysis` output.
- [ ] Validate response constraints with Jakarta Bean Validation.
- [ ] Add domain rules and controlled errors.
- [ ] Add HTTP exception handler without leaking model output or secrets.
- [ ] Write Mockito unit tests (valid/invalid/timeout/rate limit cases).
- [ ] Write MockMvc tests (valid/empty/oversized requests).
- [ ] Expand the evaluation dataset to at least 10 cases.
- [ ] Record prompt version, model deployment, latency and token usage where available.

## Review questions
1. Why is syntactically valid JSON insufficient to trust LLM output?
2. How do provider-native structured output and application validation differ?
3. Why isolate the provider behind `CodeAnalysisGenerator`?
4. What failures should be retried and why must retries be bounded?
5. How do you detect quality regression after a prompt update?

## Security
Use synthetic data. Do not commit API keys or customer code. Model output is untrusted.
