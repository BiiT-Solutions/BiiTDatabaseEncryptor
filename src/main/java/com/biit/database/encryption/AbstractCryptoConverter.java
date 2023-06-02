package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;
import jakarta.persistence.AttributeConverter;

import static com.biit.database.encryption.KeyProperty.getDatabaseEncryptionKey;

public abstract class AbstractCryptoConverter<T> implements AttributeConverter<T, String> {

    private final ICipherEngine cipherEngine;

    public AbstractCryptoConverter() {
        this(AbstractCryptoConverter.generateEngine());
    }

    public AbstractCryptoConverter(ICipherEngine cipherEngine) {
        this.cipherEngine = cipherEngine;
    }

    public static ICipherEngine generateEngine() {
        return new CBCCipherEngine();
    }

    @Override
    public String convertToDatabaseColumn(T attribute) {
        if (getDatabaseEncryptionKey() != null && !getDatabaseEncryptionKey().isEmpty() && isNotNullOrEmpty(attribute)) {
            try {
                return encrypt(attribute);
            } catch (InvalidEncryptionException e) {
                throw new RuntimeException(e);
            }
        }
        return entityAttributeToString(attribute);
    }

    @Override
    public T convertToEntityAttribute(String dbData) {
        if (getDatabaseEncryptionKey() != null && !getDatabaseEncryptionKey().isEmpty() && dbData != null && !dbData.isEmpty()) {
            try {
                return decrypt(dbData);
            } catch (InvalidEncryptionException e) {
                throw new RuntimeException(e);
            }
        }
        return stringToEntityAttribute(dbData);
    }

    protected abstract boolean isNotNullOrEmpty(T attribute);

    protected abstract T stringToEntityAttribute(String dbData);

    protected abstract String entityAttributeToString(T attribute);

    private String encrypt(T attribute) throws InvalidEncryptionException {
        return cipherEngine.encrypt(entityAttributeToString(attribute));
    }

    private T decrypt(String dbData) throws InvalidEncryptionException {
        final T entity = stringToEntityAttribute(cipherEngine.decrypt(dbData));
        EncryptorLogger.debug(this.getClass().getName(), "Decrypted value for '{}' is '{}'.", dbData, entity);
        return entity;
    }

}
