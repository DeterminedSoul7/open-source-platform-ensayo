package com.contractflow.platform.u202411402.contractmanagement.application.commandservices;

/**
 * Failure types for service contract command execution.
 */
public sealed interface ServiceContractCommandFailure permits ServiceContractCommandFailure.Duplicate {
    /**
     * @return message key associated with the failure
     */
    String messageKey();

    /**
     * Duplicate service contract failure.
     */
    record Duplicate() implements ServiceContractCommandFailure {
        @Override
        public String messageKey() {
            return "favorite.source.error.duplicate";
        }
    }
}