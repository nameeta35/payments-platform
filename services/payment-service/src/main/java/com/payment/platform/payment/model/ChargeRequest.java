package com.payment.platform.payment.model;

import jakarta.validation.constraints.*;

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

    @NotBlank
    private String deviceId;

    public String getCardToken() { return cardToken; }
    public void setCardToken(String cardToken) { this.cardToken = cardToken; }

    public Long getAmount() { return amount; }
    public void setAmount(Long amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getMerchantId() { return merchantId; }
    public void setMerchantId(String merchantId) { this.merchantId = merchantId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
}