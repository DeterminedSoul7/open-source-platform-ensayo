package com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.entities;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractStatus;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.CustomerId;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.converters.ContractIdentifierConverter;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractPeriod;
import com.contractflow.platform.u202411402.shared.domain.model.valueobjects.ContractValue;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Getter
@Entity
@NoArgsConstructor // Requerido por JPA tal como en tu ejemplo
@EntityListeners(AuditingEntityListener.class)
@Table(name = "service_contracts", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"contract_identifier"}, name = ServiceContractJpaEntity.CONTRACT_IDENTIFIER_UNIQUE_CONSTRAINT)
})
public class ServiceContractJpaEntity {

    public static final String CONTRACT_IDENTIFIER_UNIQUE_CONSTRAINT = "uk_service_contracts_contract_identifier";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contract_identifier", nullable = false, length = 256)
    @Convert(converter = ContractIdentifierConverter.class) // Tu convertidor personalizado
    private ContractIdentifier contractIdentifier;

    @Embedded
    @Column(name = "customer_id", nullable = false, length = 256)
    // Si tienes un CustomerIdAttributeConverter lo pones aquí, sino usa @Embedded o el tipo primitivo según tu diseño
    private CustomerId customerId;

    @Embedded
    private ContractPeriod period;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "total_value_amount", nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "total_value_currency", nullable = false, length = 10))
    })
    private ContractValue totalValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private ContractStatus status;

    @Column(name = "description", length = 500)
    private String description;

    @Column(nullable = false, updatable = false)
    @CreatedDate
    private Instant createdAt;

    @Column(nullable = false)
    @LastModifiedDate
    private Instant updatedAt;

    // Constructor completo siguiendo la misma estructura que compartiste
    public ServiceContractJpaEntity(Long id, ContractIdentifier contractIdentifier, CustomerId customerId,
                                    ContractPeriod period, ContractValue totalValue, ContractStatus status,
                                    String description, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.contractIdentifier = contractIdentifier;
        this.customerId = customerId;
        this.period = period;
        this.totalValue = totalValue;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}