package org.vladimirkosenko;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {

    private final LocalDateTime time;
    private final String company;
    private final BigDecimal kg;

    public Order(LocalDateTime time, String company, BigDecimal kg) {
        if (time == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company must not be empty");
        }
        if (kg == null || kg.signum() < 0) {
            throw new IllegalArgumentException("Weight must not be negative");
        }

        this.time = time;
        this.company = company;
        this.kg = kg;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getCompany() {
        return company;
    }

    public BigDecimal getKg() {
        return kg;
    }

    @Override
    public String toString() {
        return time + " " + company + " " + kg;
    }
}