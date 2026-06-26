package com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects;

public record CustomerId(Long customerId) {
    public CustomerId {
        if (customerId == null || customerId < 0) {
            throw new IllegalArgumentException("CustomerId cannot be null or less than 0");
        }
    }
}
