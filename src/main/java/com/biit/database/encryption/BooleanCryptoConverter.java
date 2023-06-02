package com.biit.database.encryption;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class BooleanCryptoConverter extends AbstractCryptoConverter<Boolean> implements AttributeConverter<Boolean, String> {

    @Override
    protected boolean isNotNullOrEmpty(Boolean attribute) {
        return attribute != null;
    }

    @Override
    protected Boolean stringToEntityAttribute(String dbData) {
        return (dbData == null || dbData.isEmpty()) ? null : Boolean.parseBoolean(dbData);
    }

    @Override
    protected String entityAttributeToString(Boolean attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
