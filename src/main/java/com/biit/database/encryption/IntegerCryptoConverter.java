package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class IntegerCryptoConverter extends AbstractCryptoConverter<Integer> implements AttributeConverter<Integer, String> {

    public IntegerCryptoConverter() {
        this(new CipherInitializer());
    }

    public IntegerCryptoConverter(CipherInitializer cipherInitializer) {
        super(cipherInitializer);
    }

    @Override
    protected boolean isNotNullOrEmpty(Integer attribute) {
        return attribute != null;
    }

    @Override
    protected Integer stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Integer.parseInt(dbData);
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid long value in database.");
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Integer attribute) {
        return attribute == null ? null : attribute.toString();
    }
}
