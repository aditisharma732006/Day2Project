package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class SalaryRaiseRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 1, message = "Percentage must be at least 1")
    @Max(value = 10, message = "Percentage must be at most 10")
    private double percentage;

    public SalaryRaiseRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}