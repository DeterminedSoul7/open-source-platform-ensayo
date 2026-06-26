package com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.mappers;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates.ServiceContract;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.entities.ServiceContractJpaEntity;

public class ServiceContractPersistenceMapper {

    /**
     * Transforma una entidad de persistencia (JPA) hacia el Aggregate Root del Dominio.
     */
    public static ServiceContract toDomain(ServiceContractJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        // Reconstruimos el objeto de dominio usando su constructor
        return new ServiceContract(
                jpaEntity.getContractIdentifier(),
                jpaEntity.getCustomerId(),
                jpaEntity.getPeriod(),
                jpaEntity.getTotalValue(),
                jpaEntity.getDescription()
        );
        // Nota: Si en tu clase de dominio ServiceContract necesitas mapear el ID de la base de datos,
        // asegúrate de tener un setter para el ID o un constructor que lo acepte.
    }

    /**
     * Transforma el Aggregate Root del Dominio hacia la entidad de persistencia (JPA).
     */
    public static ServiceContractJpaEntity toJpaEntity(ServiceContract domain) {
        if (domain == null) {
            return null;
        }

        // Mapeamos todos los campos hacia la entidad que irá a la base de datos
        return new ServiceContractJpaEntity(
                domain.getId(),
                domain.getContractIdentifier(),
                domain.getCustomerId(),
                domain.getPeriod(),
                domain.getTotalValue(),
                domain.getStatus(),
                domain.getDescription(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }
}