package com.payment.platform.payment.risk;

import com.payment.platform.payment.model.ChargeRequest;
import com.payment.platform.payment.model.RiskAssessmentResult;

public interface RiskEngine {

    RiskAssessmentResult evaluate(
            ChargeRequest request
    );
}