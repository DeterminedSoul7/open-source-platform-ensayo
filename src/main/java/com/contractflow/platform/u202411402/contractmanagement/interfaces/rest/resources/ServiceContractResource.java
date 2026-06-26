package com.contractflow.platform.u202411402.contractmanagement.interfaces.rest.resources;

public record ServiceContractResource(
        Long id,
        String contractIdentifier,
        String customerId,
        String periodStartDate,
        String periodEndDate,
        java.math.BigDecimal contractValueAmount,
        String contractValueCurrency,
        String status,
        String description
) {}
