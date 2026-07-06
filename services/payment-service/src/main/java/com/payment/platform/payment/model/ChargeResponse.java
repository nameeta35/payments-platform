package com.payment.platform.payment.model;

public class ChargeResponse {

    private String chargeId;
    private ChargeStatus status;
    private Double riskScore;

    public ChargeResponse(String chargeId, ChargeStatus status, Double riskScore) {
        this.chargeId = chargeId;
        this.status = status;
        this.riskScore = riskScore;
    }

    public String getChargeId() { return chargeId; }
    public ChargeStatus getStatus() { return status; }
    public Double getRiskScore() { return riskScore; }
}