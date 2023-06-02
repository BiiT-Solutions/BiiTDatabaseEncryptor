package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class FloatCryptoConverter extends AbstractCryptoConverter<Float> implements AttributeConverter<Float, String> {

    @Override
    protected boolean isNotNullOrEmpty(Float attribute) {
        return attribute != null;
    }

    @Override
    protected Float stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Float.parseFloat(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid float value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Float attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
