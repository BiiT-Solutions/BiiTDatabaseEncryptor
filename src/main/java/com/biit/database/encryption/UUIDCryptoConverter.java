package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter(autoApply = true)
public class UUIDCryptoConverter extends AbstractCryptoConverter<UUID> implements AttributeConverter<UUID, String> {

    @Override
    protected boolean isNotNullOrEmpty(UUID attribute) {
        return attribute != null;
    }

    @Override
    protected UUID stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : UUID.fromString(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid UUID value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(UUID attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
