package com.example.sms.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PART")
public class PartTimeStudent extends Student {

    private Integer hours;
    private Double ratePerHour;

    public PartTimeStudent() {}

    public PartTimeStudent(Integer id, String firstName, String lastName, Integer hours, Double ratePerHour) {
        super(id, firstName, lastName);
        this.hours = hours;
        this.ratePerHour = ratePerHour;
    }

    public Integer getHours() { return hours; }
    public Double getRatePerHour() { return ratePerHour; }

    @Override
    public double calculateFee() { return (hours != null && ratePerHour != null) ? hours * ratePerHour : 0.0; }
}
