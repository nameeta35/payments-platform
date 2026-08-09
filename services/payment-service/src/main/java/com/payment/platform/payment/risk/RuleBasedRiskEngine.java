package com.payment.platform.payment.risk;

import com.payment.platform.payment.model.dto.ChargeRequest;
import com.payment.platform.payment.model.enums.RiskDecision;
import com.payment.platform.payment.model.risk.RiskAssessmentResult;
import org.springframework.stereotype.Component;

@Component
public class RuleBasedRiskEngine implements RiskEngine {
    @Override
    public RiskAssessmentResult evaluate(ChargeRequest request) {
        double score = 0.0;
        RiskDecision decision;

        if (request.getAmount() > 500) {
            score += 0.4;
        }
        if (request.getAmount() > 1000) {
            score += 0.3;
        }

        if (score >= 0.8) {
            decision = RiskDecision.DECLINE;
        } else if (score >= 0.5) {
            decision = RiskDecision.REVIEW;
        } else {
            decision = RiskDecision.APPROVE;
        }
        return new RiskAssessmentResult(score, decision, "RULE_ENGINE", "rules-v1");
    }
}