package com.payment.platform.payment.service;


import com.payment.platform.payment.model.dto.*;
import com.payment.platform.payment.model.entity.*;
import com.payment.platform.payment.model.enums.*;
import com.payment.platform.payment.model.risk.RiskAssessmentResult;
import com.payment.platform.payment.repository.*;
import com.payment.platform.payment.risk.RiskEngine;


import org.springframework.stereotype.Service;



@Service
public class ChargeServiceImpl implements ChargeService {


    private final ChargeRepository chargeRepository;

    private final RiskAssessmentRepository riskRepository;

    private final RiskEngine riskEngine;



    public ChargeServiceImpl(
            ChargeRepository chargeRepository,
            RiskAssessmentRepository riskRepository,
            RiskEngine riskEngine
    ) {
        this.chargeRepository = chargeRepository;
        this.riskRepository = riskRepository;
        this.riskEngine = riskEngine;
    }



    @Override
    public ChargeResponse processCharge(
            ChargeRequest request
    ) {


        RiskAssessmentResult result =
                riskEngine.evaluate(request);



        Charge charge = new Charge();

        charge.setCardToken(request.getCardToken());
        charge.setAmount(request.getAmount());
        charge.setCurrency(request.getCurrency());
        charge.setMerchantId(request.getMerchantId());
        charge.setCustomerId(request.getCustomerId());
        charge.setDeviceId(request.getDeviceId());


        charge.setStatus(
                mapStatus(result.decision())
        );



        Charge saved =
                chargeRepository.save(charge);



        RiskAssessment assessment =
                new RiskAssessment();

        assessment.setCharge(saved);
        assessment.setRiskScore(result.riskScore());
        assessment.setDecision(result.decision());
        assessment.setEngineType(result.engineType());
        assessment.setEngineVersion(result.engineVersion());


        riskRepository.save(assessment);



        return new ChargeResponse(
                saved.getId(),
                saved.getStatus().name()
        );
    }



    private ChargeStatus mapStatus(
            RiskDecision decision
    ) {

        return switch(decision) {

            case APPROVE -> ChargeStatus.APPROVED;

            case REVIEW -> ChargeStatus.REVIEW;

            case DECLINE -> ChargeStatus.DECLINED;
        };
    }
}