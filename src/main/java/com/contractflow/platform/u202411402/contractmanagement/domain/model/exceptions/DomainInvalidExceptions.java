package com.contractflow.platform.u202411402.contractmanagement.domain.model.exceptions;

public abstract class DomainInvalidExceptions extends RuntimeException{
    public DomainInvalidExceptions(String message) {
        super(message);
    }
}