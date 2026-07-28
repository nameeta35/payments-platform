package com.payment.platform.payment.service;

import com.payment.platform.payment.model.*;

public interface ChargeService {

    ChargeResponse processCharge(
            ChargeRequest request
    );
}