package com.contractflow.platform.u202411402.shared.domain.model.valueobjects;

import java.time.LocalDate;

public record ContractPeriod(LocalDate startDate, LocalDate endDate) {
    public ContractPeriod {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }
        if (endDate.isBefore(startDate) || endDate.isEqual(startDate)) {
            throw new IllegalArgumentException("End date cannot be before or equals start date");
        }
    }
}
