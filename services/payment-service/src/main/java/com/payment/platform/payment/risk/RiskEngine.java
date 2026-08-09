package com.payment.platform.payment.risk;

import com.payment.platform.payment.model.dto.ChargeRequest;
import com.payment.platform.payment.model.risk.RiskAssessmentResult;

public interface RiskEngine {
    RiskAssessmentResult evaluate(ChargeRequest request);
}