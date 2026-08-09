package com.payment.platform.payment.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ChargeRequest {

    @NotBlank
    private String cardToken;

    @NotNull
    @Positive
    private Long amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String merchantId;

    @NotBlank
    private String customerId;

    private String deviceId;


    public String getCardToken() {
        return cardToken;
    }

    public Long getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getDeviceId() {
        return deviceId;
    }
}