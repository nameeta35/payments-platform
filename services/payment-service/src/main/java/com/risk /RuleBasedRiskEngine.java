package com.payment.platform.payment.risk;

import com.payment.platform.payment.model.*;
import org.springframework.stereotype.Component;


@Component
public class RuleBasedRiskEngine implements RiskEngine {


    @Override
    public RiskAssessmentResult evaluate(
            ChargeRequest request
    ) {

        double score = 0.0;


        if (request.getAmount() > 500) {
            score += 0.4;
        }


        if (merchantProfile.getRiskTier() == RiskTier.HIGH) {
            score += 0.3;
        }

        RiskDecision decision;


        if (score >= 0.8) {
            decision = RiskDecision.DECLINE;
        } 
        else if (score >= 0.5) {
            decision = RiskDecision.REVIEW;
        } 
        else {
            decision = RiskDecision.APPROVE;
        }


        return new RiskAssessmentResult(
                score,
                decision,
                "RULE_ENGINE",
                "rules-v1"
        );
    }
}