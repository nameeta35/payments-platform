package com.payment.platform.payment.service;

import com.payment.platform.payment.model.dto.ChargeRequest;
import com.payment.platform.payment.model.dto.ChargeResponse;

public interface ChargeService {

    ChargeResponse processCharge(
            ChargeRequest request
    );
}