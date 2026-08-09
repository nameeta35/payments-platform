package com.payment.platform.payment.controller;

import com.payment.platform.payment.model.dto.ChargeRequest;
import com.payment.platform.payment.model.dto.ChargeResponse;
import com.payment.platform.payment.service.ChargeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/charges")
public class ChargeController {

    private final ChargeService chargeService;

    public ChargeController(ChargeService chargeService) {
        this.chargeService = chargeService;
    }

    @PostMapping
    public ChargeResponse createCharge(@RequestBody @Valid ChargeRequest request) {
        return chargeService.processCharge(request);
    }
   
}