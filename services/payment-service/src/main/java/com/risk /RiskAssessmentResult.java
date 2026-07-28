package com.payment.platform.payment.model.risk;


import com.payment.platform.payment.model.enums.RiskDecision;


public record RiskAssessmentResult(

        double riskScore,

        RiskDecision decision,

        String engineType,

        String engineVersion

) {}