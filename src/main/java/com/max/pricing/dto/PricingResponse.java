package com.max.pricing.dto;

public class PricingResponse {

    private double adjustedPrice;
    private double demandScore;
    private String explanation;

    public PricingResponse(double adjustedPrice, double demandScore, String explanation) {
        this.adjustedPrice = adjustedPrice;
        this.demandScore = demandScore;
        this.explanation = explanation;
    }

    public double getAdjustedPrice() { return adjustedPrice; }
    public double getDemandScore() { return demandScore; }
    public String getExplanation() { return explanation; }
}