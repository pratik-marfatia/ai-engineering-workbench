Act as a Senior AI Application Architect.

Review the AI gateway implementation in this repository without modifying any files.

Evaluate the following:

1. Whether the implementation follows Dependency Inversion and Ports and Adapters architecture.
2. Whether the Controller and Service layers are independent of Spring AI and model providers.
3. Whether any provider-specific configuration leaks into business logic.
4. Whether the gateway handles model invocation and response conversion failures appropriately.
5. Whether the service can be tested without a running LLM.
6. Whether switching between real and mock implementations requires business logic changes.
7. Whether the gateway abstraction introduces unnecessary complexity.

For each finding, provide:
- Severity
- File and method reference
- Supporting evidence
- Architectural impact
- Recommended improvement

Do not invent business requirements or report issues without supporting code evidence.