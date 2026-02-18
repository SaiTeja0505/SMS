package com.example.sms.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("FULL")
public class FullTimeStudent extends Student {

    private Double annualFee;

    public FullTimeStudent() {}

    public FullTimeStudent(Integer id, String firstName, String lastName, Double annualFee) {
        super(id, firstName, lastName);
        this.annualFee = annualFee;
    }

    public Double getAnnualFee() { return annualFee; }

    @Override
    public double calculateFee() { return annualFee != null ? annualFee : 0.0; }
}
