# API example

POST /api/ai/analyze
Content-Type: application/json

{"code":"function double(x) { return x * 2; }"}

Expected eventual response shape:
{"summary":"Doubles the input","riskLevel":"LOW","findings":[],"recommendations":["Document expected input types"],"requiresHumanReview":false}

The initial gateway is a TODO; this request will fail until model integration is implemented.
