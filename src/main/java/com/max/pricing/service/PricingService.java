package com.max.pricing.service;

import com.max.pricing.dto.PricingRequest;
import com.max.pricing.dto.PricingResponse;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public PricingResponse calculatePrice(PricingRequest request) {

        double demandScore = calculateDemandScore(request);
        double adjustedPrice = request.getBasePrice() * demandScore;

        String explanation = generateExplanation(demandScore);

        return new PricingResponse(adjustedPrice, demandScore, explanation);
    }

    private double calculateDemandScore(PricingRequest request) {

        double seatFactor = 1 - ((double) request.getSeatsRemaining() / request.getTotalSeats());

        double bookingVelocity = (request.getBookingsLastHour() * 2.0 +
                request.getBookingsLast24Hours() * 0.5) / 100.0;

        double timeFactor = 1 + (1.0 / (request.getHoursUntilDeparture() + 1));

        double demandScore = 1 + seatFactor + bookingVelocity;
        demandScore *= timeFactor;

        if (demandScore < 0.5) demandScore = 0.5;
        if (demandScore > 3.0) demandScore = 3.0;

        return demandScore;
    }

    private String generateExplanation(double demandScore) {

        if (demandScore > 1.5) {
            return "High demand detected. Price increased.";
        } else if (demandScore < 1.0) {
            return "Low demand detected. Price decreased.";
        } else {
            return "Moderate demand. Base pricing applied.";
        }
    }
}