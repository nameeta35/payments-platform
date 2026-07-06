package com.payment.platform.payment.service;

import com.payment.platform.payment.model.*;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChargeService {

    public ChargeResponse processCharge(ChargeRequest request) {

        // STEP 1: mock risk scoring (AI will replace this later)
        double riskScore = calculateRisk(request);

        // STEP 2: decision engine
        ChargeStatus status = decide(riskScore);

        return new ChargeResponse(
                generateChargeId(),
                status,
                riskScore
        );
    }

    private double calculateRisk(ChargeRequest request) {
        double score = 0.1;

        if (request.getAmount() > 500) score += 0.4;
        if (request.getDeviceId().startsWith("new")) score += 0.3;
        if (request.getMerchantId().equalsIgnoreCase("high-risk")) score += 0.4;

        return Math.min(score, 1.0);
    }

    private ChargeStatus decide(double riskScore) {
        if (riskScore > 0.75) return ChargeStatus.DECLINED;
        if (riskScore > 0.4) return ChargeStatus.REVIEW;
        return ChargeStatus.APPROVED;
    }

    private String generateChargeId() {
        return "ch_" + UUID.randomUUID();
    }
}