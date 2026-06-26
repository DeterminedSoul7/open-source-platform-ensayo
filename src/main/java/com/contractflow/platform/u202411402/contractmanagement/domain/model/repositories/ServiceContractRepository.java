package com.contractflow.platform.u202411402.contractmanagement.domain.model.repositories;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates.ServiceContract;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ServiceContractRepository {
    ServiceContract save(ServiceContract contract);

    Optional<ServiceContract> findById(Long id);

    List<ServiceContract> findAll();

    boolean existsByContractIdentifier(ContractIdentifier contractIdentifier);
    void delete(ServiceContract contract);
}