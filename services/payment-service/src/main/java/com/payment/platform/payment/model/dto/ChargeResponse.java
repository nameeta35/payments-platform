package com.payment.platform.payment.model.dto;

import com.payment.platform.payment.model.enums.ChargeStatus;

public record ChargeResponse(
        String chargeId,
        ChargeStatus status
) {}