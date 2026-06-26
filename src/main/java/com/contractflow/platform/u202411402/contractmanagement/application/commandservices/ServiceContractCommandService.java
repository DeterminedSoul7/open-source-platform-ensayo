package com.contractflow.platform.u202411402.contractmanagement.application.commandservices;

import com.contractflow.platform.u202411402.contractmanagement.application.commands.CreateServiceContractCommand;
import com.contractflow.platform.u202411402.contractmanagement.domain.model.aggregates.ServiceContract;
import com.contractflow.platform.u202411402.shared.application.result.Result;
import org.springframework.transaction.annotation.Transactional;

public interface ServiceContractCommandService {

    @Transactional
    Result<ServiceContract, ServiceContractCommandFailure> handle(CreateServiceContractCommand command);
}
