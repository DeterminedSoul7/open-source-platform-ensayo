package com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.repositories;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.entities.ServiceContractJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ServiceContractJpaRepository extends JpaRepository<ServiceContractJpaEntity, Long> {

    // Busca la entidad JPA usando el Value Object (que JPA convierte a String por detrás)
    Optional<ServiceContractJpaEntity> findByContractIdentifier(ContractIdentifier contractIdentifier);

    // Método que te faltaba para que el pre-check del CommandService funcione
    boolean existsByContractIdentifier(ContractIdentifier contractIdentifier);
}