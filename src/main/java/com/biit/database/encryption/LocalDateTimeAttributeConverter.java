package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

@Deprecated
@Converter(autoApply = false)
public class LocalDateTimeAttributeConverter extends AbstractCryptoConverter<LocalDateTime> implements AttributeConverter<LocalDateTime, String> {

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private final DateTimeFormatter formatterOffset = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSx", Locale.getDefault());

    @Override
    protected boolean isNotNullOrEmpty(LocalDateTime attribute) {
        return attribute != null;
    }

    @Override
    protected LocalDateTime stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : LocalDateTime.parse(dbData);
        } catch (DateTimeParseException nfe) {
            try {
                // From some SQL Script.
                return LocalDateTime.parse(dbData, formatter);
            } catch (DateTimeParseException dte) {
                try {
                    //Try with offset.
                    return OffsetDateTime.parse(dbData, formatterOffset).toLocalDateTime();
                } catch (DateTimeParseException e) {
                    EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid LocalDateTime value '{}' in database.", dbData);
                    return null;
                }
            }
        }
    }

    @Override
    protected String entityAttributeToString(LocalDateTime attribute) {
        return attribute == null ? null : attribute.toString() + "";
    }
}
