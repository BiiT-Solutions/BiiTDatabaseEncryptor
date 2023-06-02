package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.sql.Timestamp;

@Converter(autoApply = true)
public class TimestampCryptoConverter extends AbstractCryptoConverter<Timestamp> implements AttributeConverter<Timestamp, String> {

    @Override
    protected boolean isNotNullOrEmpty(Timestamp attribute) {
        return attribute != null;
    }

    @Override
    protected Timestamp stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : new Timestamp(Long.parseLong(dbData));
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid Timestamp value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Timestamp attribute) {
        return attribute == null ? null : String.valueOf(attribute.getTime());
    }
}
