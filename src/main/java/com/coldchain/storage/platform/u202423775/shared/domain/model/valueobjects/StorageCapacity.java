package com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record StorageCapacity(BigDecimal amount, String unit) {

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("Capacity amount is required");
        }

        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }

        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Capacity supports up to two decimal places");
        }

        if (unit == null || (!unit.equals("KG") && !unit.equals("TON"))) {
            throw new IllegalArgumentException("Capacity unit must be KG or TON");
        }

        amount = amount.setScale(2, RoundingMode.UNNECESSARY);

        if (amount.precision() > 15) {
            throw new IllegalArgumentException("Capacity exceeds DECIMAL(15,2)");
        }
    }

    public StorageCapacity subtract(StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("Capacity is required");
        }

        if (!unit.equals(other.unit())) {
            throw new IllegalArgumentException("Capacity units must match");
        }

        if (amount.compareTo(other.amount()) < 0) {
            throw new IllegalArgumentException("Insufficient capacity");
        }

        return new StorageCapacity(amount.subtract(other.amount()), unit);
    }
}