package com.contractflow.platform.u202411402.contractmanagement.interfaces.rest.resources;

public record CreateServiceContractResource(
        java.util.UUID contractIdentifier,
        java.util.UUID customerId,
        java.time.LocalDate startDate,
        java.time.LocalDate endDate,
        java.math.BigDecimal amount,
        String currency,
        String description
) {
}
