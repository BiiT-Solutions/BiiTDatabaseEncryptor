package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;

import java.util.Locale;

public class LocaleCryptoConverter extends AbstractCryptoConverter<Locale> implements AttributeConverter<Locale, String> {

    @Override
    protected boolean isNotNullOrEmpty(Locale attribute) {
        return attribute != null;
    }

    @Override
    protected Locale stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Locale.forLanguageTag(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid Locale value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Locale attribute) {
        return attribute == null ? null : attribute.toLanguageTag();
    }
}
