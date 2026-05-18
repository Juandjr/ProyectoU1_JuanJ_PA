package com.proyecto.juanj.model;

import jakarta.validation.constraints.Min;

public class ExperienceRequest {

    @Min(0)
    private int amount;

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
