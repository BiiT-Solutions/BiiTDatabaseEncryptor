package com.biit.database.encryption;

import jakarta.persistence.AttributeConverter;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static com.biit.database.encryption.KeyProperty.getDatabaseEncryptionKey;


/**
 * SHA-512 implementation for encrypting and decrypt.
 */
@SuppressWarnings("squid:S5542")
public class SHA512HashGenerator implements AttributeConverter<String, String> {

    private static final String ALGORITHM = "SHA-512";
    private static final int HEX_VALUE = 16;

    //User later for defining the database column.
    public static final int ALGORITHM_LENGTH = 150;
    private static final int TO_32_BITS = 0xff;
    private static final int NINTH_BIT_TO_1 = 0x100;

    @Override
    public String convertToDatabaseColumn(String attribute) {
        return createHash(attribute);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        //It is a hash that cannot be reverted.
        return null;
    }

    public static String createHash(String attribute) {
        if (attribute == null) {
            return null;
        }
        try {
            final MessageDigest messageDigest = MessageDigest.getInstance(ALGORITHM);
            if (getDatabaseEncryptionKey() != null) {
                messageDigest.update(getDatabaseEncryptionKey().getBytes(StandardCharsets.UTF_8));
            }
            final byte[] bytes = messageDigest.digest(attribute.getBytes(StandardCharsets.UTF_8));
            final StringBuilder sb = new StringBuilder();
            for (byte aByte : bytes) {
                sb.append(Integer.toString((aByte & TO_32_BITS) + NINTH_BIT_TO_1, HEX_VALUE).substring(1));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new InvalidEncryptionException(e);
        }
    }
}
