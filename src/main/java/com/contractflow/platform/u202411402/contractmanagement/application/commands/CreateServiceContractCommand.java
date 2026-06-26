package com.contractflow.platform.u202411402.contractmanagement.application.commands;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.CustomerId;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractPeriod;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractValue;

/**
 * Command for creating a service contract.
 *
 * @param contractIdentifier contract identifier value object
 * @param customerId         customer identifier value object
 * @param period             contract period value object
 * @param totalValue         contract total value object
 * @param description        contract description string
 */
public record CreateServiceContractCommand(
        ContractIdentifier contractIdentifier,
        CustomerId customerId,
        ContractPeriod period,
        ContractValue totalValue,
        String description
) {
    /**
     * Validates the command.
     * Null-checks guard against a null reference being passed for mandatory parameters.
     * Internal constraints are enforced by the value objects' constructors.
     *
     * @throws IllegalArgumentException if any mandatory parameter is null.
     */
    public CreateServiceContractCommand {
        if (contractIdentifier == null) {
            throw new IllegalArgumentException("contractIdentifier cannot be null");
        }
        if (customerId == null) {
            throw new IllegalArgumentException("customerId cannot be null");
        }
        if (period == null) {
            throw new IllegalArgumentException("period cannot be null");
        }
        if (totalValue == null) {
            throw new IllegalArgumentException("totalValue cannot be null");
        }
    }
}