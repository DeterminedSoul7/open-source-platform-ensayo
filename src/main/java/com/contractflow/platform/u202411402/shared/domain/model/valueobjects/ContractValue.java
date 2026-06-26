package com.contractflow.platform.u202411402.shared.domain.model.valueobjects;

import java.math.BigDecimal;

public record ContractValue(BigDecimal value) {
    public ContractValue {
        if (value == null) {
            throw new IllegalArgumentException("Contract value cannot be null");
        }
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Contract value must be higher than 0.");
        }
    }
}
