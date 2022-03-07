package com.biit.database.encryption;

import com.biit.cipher.CipherInitializer;
import com.biit.database.encryption.logger.EncryptorLogger;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.persistence.AttributeConverter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import static com.biit.cipher.EncryptionConfiguration.encryptionKey;

public abstract class AbstractCryptoConverter<T> implements AttributeConverter<T, String> {

    @Override
    public String convertToDatabaseColumn(T attribute) {
        if (encryptionKey != null && !encryptionKey.isEmpty() && isNotNullOrEmpty(attribute)) {
            try {
                return encrypt(CipherInitializer.getCipherForEncrypt(), attribute);
            } catch (NoSuchAlgorithmException | InvalidKeyException | InvalidAlgorithmParameterException | BadPaddingException |
                    NoSuchPaddingException | IllegalBlockSizeException | InvalidKeySpecException e) {
                throw new RuntimeException(e);
            }
        }
        return entityAttributeToString(attribute);
    }

    @Override
    public T convertToEntityAttribute(String dbData) {
        if (encryptionKey != null && !encryptionKey.isEmpty() && dbData != null && !dbData.isEmpty()) {
            try {
                return decrypt(CipherInitializer.getCipherForDecrypt(), dbData);
            } catch (NoSuchAlgorithmException | InvalidKeyException | InvalidAlgorithmParameterException |
                    BadPaddingException | NoSuchPaddingException | IllegalBlockSizeException | InvalidKeySpecException e) {
                throw new RuntimeException(e);
            }
        }
        return stringToEntityAttribute(dbData);
    }

    protected abstract boolean isNotNullOrEmpty(T attribute);

    protected abstract T stringToEntityAttribute(String dbData);

    protected abstract String entityAttributeToString(T attribute);

    private byte[] callCipherDoFinal(Cipher cipher, byte[] bytes) throws IllegalBlockSizeException, BadPaddingException {
        return cipher.doFinal(bytes);
    }

    private String encrypt(Cipher cipher, T attribute) throws IllegalBlockSizeException, BadPaddingException {
        final byte[] bytesToEncrypt = entityAttributeToString(attribute).getBytes(StandardCharsets.UTF_8);
        final byte[] encryptedBytes = callCipherDoFinal(cipher, bytesToEncrypt);
        final String encodedValue = Base64.getEncoder().encodeToString(encryptedBytes);
        EncryptorLogger.debug(this.getClass().getName(), "Encrypted value for '{}' is '{}'.", attribute, encodedValue);
        return encodedValue;
    }

    private T decrypt(Cipher cipher, String dbData) throws IllegalBlockSizeException, BadPaddingException {
        final byte[] encryptedBytes = Base64.getDecoder().decode(dbData.getBytes(StandardCharsets.UTF_8));
        final byte[] decryptedBytes = callCipherDoFinal(cipher, encryptedBytes);
        final T entity = stringToEntityAttribute(new String(decryptedBytes, Charset.defaultCharset()));
        EncryptorLogger.debug(this.getClass().getName(), "Decrypted value for '{}' is '{}'.", dbData, entity);
        return entity;
    }
}
