package com.payment.platform.payment.repository;


import com.payment.platform.payment.model.entity.Charge;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ChargeRepository 
        extends JpaRepository<Charge,String> {

}