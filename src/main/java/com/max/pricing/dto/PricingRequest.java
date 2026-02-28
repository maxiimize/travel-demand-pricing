package com.max.pricing.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class PricingRequest {

    @NotNull
    @Min(0)
    private Double basePrice;

    @NotNull
    @Min(1)
    private Integer totalSeats;

    @NotNull
    @Min(0)
    private Integer seatsRemaining;

    @NotNull
    @Min(0)
    private Integer bookingsLastHour;

    @NotNull
    @Min(0)
    private Integer bookingsLast24Hours;

    @NotNull
    @Min(0)
    private Integer hoursUntilDeparture;

    public Double getBasePrice() { return basePrice; }
    public Integer getTotalSeats() { return totalSeats; }
    public Integer getSeatsRemaining() { return seatsRemaining; }
    public Integer getBookingsLastHour() { return bookingsLastHour; }
    public Integer getBookingsLast24Hours() { return bookingsLast24Hours; }
    public Integer getHoursUntilDeparture() { return hoursUntilDeparture; }

    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
    public void setSeatsRemaining(Integer seatsRemaining) { this.seatsRemaining = seatsRemaining; }
    public void setBookingsLastHour(Integer bookingsLastHour) { this.bookingsLastHour = bookingsLastHour; }
    public void setBookingsLast24Hours(Integer bookingsLast24Hours) { this.bookingsLast24Hours = bookingsLast24Hours; }
    public void setHoursUntilDeparture(Integer hoursUntilDeparture) { this.hoursUntilDeparture = hoursUntilDeparture; }
}