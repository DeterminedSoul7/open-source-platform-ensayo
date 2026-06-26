package com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates.ServiceContract;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.repositories.ServiceContractRepository;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.entities.ServiceContractJpaEntity;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.mappers.ServiceContractPersistenceMapper;
import com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.repositories.ServiceContractJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component("serviceContractPersistenceAdapter")
public class ServiceContractPersistenceAdapter implements ServiceContractRepository {

    private final ServiceContractJpaRepository serviceContractJpaRepository;

    // Inyección del repositorio Spring Data JPA
    public ServiceContractPersistenceAdapter(ServiceContractJpaRepository serviceContractJpaRepository) {
        this.serviceContractJpaRepository = serviceContractJpaRepository;
    }

    @Override
    public ServiceContract save(ServiceContract serviceContract) {
        ServiceContractJpaEntity jpaEntity = ServiceContractPersistenceMapper.toJpaEntity(serviceContract);
        ServiceContractJpaEntity savedEntity = serviceContractJpaRepository.save(jpaEntity);
        return ServiceContractPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<ServiceContract> findById(Long id) {
        return serviceContractJpaRepository.findById(id)
                .map(ServiceContractPersistenceMapper::toDomain);
    }

    @Override
    public List<ServiceContract> findAll() {
        return serviceContractJpaRepository.findAll().stream()
                .map(ServiceContractPersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(ServiceContract serviceContract) {
        ServiceContractJpaEntity jpaEntity = ServiceContractPersistenceMapper.toJpaEntity(serviceContract);
        serviceContractJpaRepository.delete(jpaEntity);
    }

    // ==========================================
    // Métodos nuevos agregados para cumplir la interfaz
    // ==========================================

    @Override
    public Optional<ServiceContract> findByContractIdentifier(ContractIdentifier contractIdentifier) {
        // Busca la JpaEntity en la BD y la transforma al Aggregate Root (Dominio)
        return serviceContractJpaRepository.findByContractIdentifier(contractIdentifier)
                .map(ServiceContractPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByContractIdentifier(ContractIdentifier contractIdentifier) {
        // Delegación directa al repositorio de Spring Data para el pre-check del servicio
        return serviceContractJpaRepository.existsByContractIdentifier(contractIdentifier);
    }
}