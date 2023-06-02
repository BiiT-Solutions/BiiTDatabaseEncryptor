package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class IntegerCryptoConverter extends AbstractCryptoConverter<Integer> implements AttributeConverter<Integer, String> {

    @Override
    protected boolean isNotNullOrEmpty(Integer attribute) {
        return attribute != null;
    }

    @Override
    protected Integer stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Integer.parseInt(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid integer value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Integer attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
