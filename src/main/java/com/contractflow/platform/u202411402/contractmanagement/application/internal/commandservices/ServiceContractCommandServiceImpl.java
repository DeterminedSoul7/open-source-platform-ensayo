package com.contractflow.platform.u202411402.contractmanagement.application.internal.commandservices;

import com.contractflow.platform.u202411402.contractmanagement.application.commands.CreateServiceContractCommand;
import com.contractflow.platform.u202411402.contractmanagement.application.commandservices.ServiceContractCommandFailure;
import com.contractflow.platform.u202411402.contractmanagement.application.commandservices.ServiceContractCommandService;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates.ServiceContract;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.repositories.ServiceContractRepository;
import com.contractflow.platform.u202411402.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service for service contract command operations.
 * Handles duplicate contract identifier constraints by returning an application-layer failure.
 */
@Slf4j
@Service
public class ServiceContractCommandServiceImpl implements ServiceContractCommandService {

    // Esta constante coincide exactamente con la que definimos en la JpaEntity
    private static final String DUPLICATE_CONTRACT_IDENTIFIER_CONSTRAINT = "uk_service_contracts_contract_identifier";
    private final ServiceContractRepository serviceContractRepository;

    public ServiceContractCommandServiceImpl(ServiceContractRepository serviceContractRepository) {
        this.serviceContractRepository = serviceContractRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Transactional
    @Override
    public Result<ServiceContract, ServiceContractCommandFailure> handle(CreateServiceContractCommand command) {
        // 1. Pre-check defensivo para evitar llamadas innecesarias a la BD si ya sabemos que existe
        // Nota: Asegúrate de añadir existsByContractIdentifier(ContractIdentifier id) en tu interfaz de repositorio si lo usas
        if (serviceContractRepository.existsByContractIdentifier(command.contractIdentifier())) {
            log.warn("Duplicate service contract detected (pre-check): contractIdentifier={}", command.contractIdentifier().value());
            return duplicateResult();
        }

        try {
            // 2. Crear la instancia del aggregate root usando el constructor de negocio
            var serviceContract = new ServiceContract(
                    command.contractIdentifier(),
                    command.customerId(),
                    command.period(),
                    command.totalValue(),
                    command.description()
            );

            // 3. Persistir usando el puerto/repositorio del dominio
            var createdContract = serviceContractRepository.save(serviceContract);
            log.info("Service contract created: contractIdentifier={}, id={}",
                    command.contractIdentifier().value(), createdContract.getId());

            return Result.success(createdContract);

        } catch (DataIntegrityViolationException exception) {
            // 4. Captura de excepciones concurrentes por si el pre-check no lo atrapó a tiempo
            if (isDuplicateContractViolation(exception)) {
                log.warn("Duplicate service contract detected (constraint violation): contractIdentifier={}",
                        command.contractIdentifier().value());
                return duplicateResult();
            }
            log.error("Unexpected data integrity violation saving service contract: contractIdentifier={}",
                    command.contractIdentifier().value(), exception);
            throw exception;
        }
    }

    private Result<ServiceContract, ServiceContractCommandFailure> duplicateResult() {
        return Result.failure(new ServiceContractCommandFailure.Duplicate());
    }

    /**
     * Detects whether a data integrity violation corresponds to the contract identifier unique constraint.
     */
    private boolean isDuplicateContractViolation(DataIntegrityViolationException exception) {
        Throwable violationCause = exception;
        while (violationCause != null) {
            String message = violationCause.getMessage();
            if (message != null && message.contains(DUPLICATE_CONTRACT_IDENTIFIER_CONSTRAINT)) {
                return true;
            }
            violationCause = violationCause.getCause();
        }
        return false;
    }
}