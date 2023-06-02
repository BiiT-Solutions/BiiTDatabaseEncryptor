package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

@Converter(autoApply = true)
public class LocalTimeCryptoConverter extends AbstractCryptoConverter<LocalTime> implements AttributeConverter<LocalTime, String> {

    @Override
    protected boolean isNotNullOrEmpty(LocalTime attribute) {
        return attribute != null;
    }

    @Override
    protected LocalTime stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : LocalTime.parse(dbData);
        } catch (DateTimeParseException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid LocalTime value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(LocalTime attribute) {
        return attribute == null ? null : String.valueOf(attribute);
    }
}
