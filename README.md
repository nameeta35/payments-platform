# payments-platform
Monorepo-based fintech-style payment system inspired by production architectures used in modern payment platforms

## Architecture Decisions

Key design decisions are documented using Architecture Decision Records (ADRs):

- [ADR-001: Separate Risk Assessment from Charge Entity](docs/architecture/ADR-001-risk-assessment-model-design.md)

## Production Considerations

### Risk Latency

Not every transaction requires full ML evaluation.

The system can classify transactions:

- trusted recurring payments → lightweight checks
- normal payments → rules + scoring
- suspicious payments → ML + external providers


### Reliability

Risk service failures should not automatically fail payments.

Future improvements:

- timeout handling
- circuit breakers
- fallback decisions
- asynchronous review workflows
