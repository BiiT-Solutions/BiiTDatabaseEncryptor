package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class LongCryptoConverter extends AbstractCryptoConverter<Long> implements AttributeConverter<Long, String> {

    @Override
    protected boolean isNotNullOrEmpty(Long attribute) {
        return attribute != null;
    }

    @Override
    protected Long stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Long.parseLong(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid long value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Long attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
