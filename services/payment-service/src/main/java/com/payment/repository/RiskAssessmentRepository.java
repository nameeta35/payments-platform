package com.payment.platform.payment.repository;


import com.payment.platform.payment.model.entity.RiskAssessment;

import org.springframework.data.jpa.repository.JpaRepository;


public interface RiskAssessmentRepository
        extends JpaRepository<RiskAssessment,String> {

}