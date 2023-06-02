package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DoubleCryptoConverter extends AbstractCryptoConverter<Double> implements AttributeConverter<Double, String> {

    @Override
    protected boolean isNotNullOrEmpty(Double attribute) {
        return attribute != null;
    }

    @Override
    protected Double stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Double.parseDouble(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid double value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Double attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
