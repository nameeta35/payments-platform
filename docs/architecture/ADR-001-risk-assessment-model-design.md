# ADR-001: Separate Risk Assessment from Charge Entity

## Status
Accepted

## Context

Initially, riskScore was considered as a field inside the Charge entity.

Example:

Charge
- id
- amount
- status
- riskScore

However, payment processing and risk evaluation have different lifecycles.

A payment can move through:

CREATED → AUTHORIZED → CAPTURED → REFUNDED

Risk evaluation can evolve independently:

EVALUATED → MODEL_UPDATED → MANUAL_REVIEW

## Decision

Create a separate RiskAssessment entity.

Schema:

Charge
---------
id
amount
currency
status


RiskAssessment
---------
id
chargeId
riskScore
decision
modelVersion
createdAt


## Why?

Benefits:

1. Allows multiple risk evaluations per payment
2. Supports versioning of future risk engines and ML models
3. Allows AI model upgrades without changing payment schema
4. Enables auditability

Example:

A charge may have:

RiskAssessment v1:
score=0.72

RiskAssessment v2:
score=0.91

without modifying the original payment record.

## Alternatives Considered

### Store riskScore in Charge

Pros:
- simpler schema
- fewer joins

Cons:
- tightly couples payment and risk domains
- difficult to support multiple models

Rejected because this system is designed to evolve into an AI-powered risk platform.