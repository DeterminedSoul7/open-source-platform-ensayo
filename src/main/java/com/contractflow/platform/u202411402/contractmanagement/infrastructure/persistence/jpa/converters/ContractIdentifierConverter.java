package com.contractflow.platform.u202411402.contractmanagement.infrastructure.persistence.jpa.converters;

import com.contractflow.platform.u202411402.contractmanagement.domain.model.valueobjects.ContractIdentifier;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class ContractIdentifierConverter implements AttributeConverter<ContractIdentifier, String> {
    @Override
    public String convertToDatabaseColumn(ContractIdentifier attribute) {

        return attribute == null ? null : attribute.value().toString();
    }
    @Override
    public ContractIdentifier convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new ContractIdentifier(UUID.fromString(dbData));
    }
}
