package com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects;
import java.util.UUID;
public record ContractIdentifier(UUID value) {
    public ContractIdentifier {
        if (value == null) {
            throw new IllegalArgumentException("ContractIdentifier cannot be null");
        }
    }
}
