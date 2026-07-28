package com.payment.platform.payment.model;

public class ChargeResponse {

    private String chargeId;
    private ChargeStatus status;

    public ChargeResponse(String chargeId, ChargeStatus status) {
        this.chargeId = chargeId;
        this.status = status;
    }

    public String getChargeId() { return chargeId; }
    public ChargeStatus getStatus() { return status; }
}