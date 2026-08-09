package com.payment.platform.payment.model.entity;

import com.payment.platform.payment.model.entity.Charge;
import com.payment.platform.payment.model.enums.RiskDecision;
import jakarta.persistence.*;

@Entity
@Table(name = "risk_assessments")
public class RiskAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    //A charge can have multiple risk assessments
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "charge_id", nullable = false)
    private Charge charge;

    @Column(nullable = false)
    private Double riskScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RiskDecision decision;

    @Column(nullable = false)
    private String engineType;

    @Column(nullable = false)
    private String engineVersion;

    public void setCharge(Charge charge) {
        this.charge = charge;
    }

    public void setRiskScore(Double riskScore) {
        this.riskScore = riskScore;
    }

    public void setDecision(RiskDecision decision) {
        this.decision = decision;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public void setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
    }
}