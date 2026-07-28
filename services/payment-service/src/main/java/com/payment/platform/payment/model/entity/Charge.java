package com.payment.platform.payment.model.entity;


import com.payment.platform.payment.model.enums.ChargeStatus;

import jakarta.persistence.*;

import java.time.Instant;


@Entity
@Table(name="charges")
public class Charge {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;


    @Column(nullable=false)
    private String cardToken;


    @Column(nullable=false)
    private Long amount;


    @Column(nullable=false)
    private String currency;


    @Column(nullable=false)
    private String merchantId;


    @Column(nullable=false)
    private String customerId;


    private String deviceId;


    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private ChargeStatus status;


    private Instant createdAt;



    @PrePersist
    void prePersist() {
        createdAt = Instant.now();
    }



    public String getId() {
        return id;
    }


    public void setCardToken(String cardToken) {
        this.cardToken = cardToken;
    }


    public void setAmount(Long amount) {
        this.amount = amount;
    }


    public void setCurrency(String currency) {
        this.currency = currency;
    }


    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }


    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }


    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }


    public void setStatus(ChargeStatus status) {
        this.status = status;
    }


    public ChargeStatus getStatus() {
        return status;
    }
}