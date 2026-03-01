package com.max.pricing.controller;

import com.max.pricing.dto.PricingRequest;
import com.max.pricing.dto.PricingResponse;
import com.max.pricing.service.PricingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping("/calculate")
    public PricingResponse calculate(@Valid @RequestBody PricingRequest request) {
        return pricingService.calculatePrice(request);
    }
}