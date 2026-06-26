package com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractStatus;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.CustomerId;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractPeriod;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractValue;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.util.Objects;

@Setter
@Getter
public class ServiceContract {
    private Long id;

    private ContractIdentifier contractIdentifier;

    private CustomerId customerId;

    private ContractPeriod period;

    private ContractValue totalValue;

    private ContractStatus status;

    private String description;

    private Instant createdAt;

    private Instant updatedAt;

    // Constructor vacío requerido por JPA
    protected ServiceContract() {}

    // Constructor principal
    public ServiceContract(ContractIdentifier contractIdentifier, CustomerId customerId,
                           ContractPeriod period, ContractValue totalValue, String description) {
        this.contractIdentifier = contractIdentifier;
        this.customerId = customerId;
        this.period = period;
        this.totalValue = totalValue;
        this.status = ContractStatus.DRAFT;
        this.description = description;
    }

    public void activate() { this.status = ContractStatus.ACTIVE; }
    public void terminate() { this.status = ContractStatus.TERMINATED; }
}
