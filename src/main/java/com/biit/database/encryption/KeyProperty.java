package com.biit.database.encryption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KeyProperty {

    private static String databaseEncryptionKey;
    private static String databasePublicKey;
    private static String databasePrivateKey;
    private static String databaseNonce;
    private static String databaseSalt;

    public KeyProperty(@Value("${database.encryption.key:#{null}}") String databaseEncryptionKey,
                       @Value("${database.encryption.salt:#{null}}") String databaseSalt,
                       @Value("${database.public.key:#{null}}") String databasePublicKey,
                       @Value("${database.private.key:#{null}}") String databasePrivateKey,
                       @Value("${database.nonce:#{null}}") String databaseNonce,
                       @Value("${encryption.key:#{null}}") String encryptionKey,
                       @Value("${encryption.salt:#{null}}") String encryptionSalt) {
        setDatabaseEncryptionKey(databaseEncryptionKey);
        if (encryptionKey != null && databaseEncryptionKey == null) {
            setDatabaseEncryptionKey(encryptionKey);
        }
        setDatabasePublicKey(databasePublicKey);
        setDatabasePrivateKey(databasePrivateKey);
        setDatabaseNonce(databaseNonce);
        setDatabaseSalt(databaseSalt);
        if (encryptionSalt != null && databaseSalt == null) {
            setDatabaseEncryptionKey(encryptionSalt);
        }
    }

    public static String getDatabaseEncryptionKey() {
        return databaseEncryptionKey;
    }

    private static synchronized void setDatabaseEncryptionKey(String databaseEncryptionKey) {
        KeyProperty.databaseEncryptionKey = databaseEncryptionKey;
    }

    private static synchronized void setDatabaseNonce(String databaseNonce) {
        KeyProperty.databaseNonce = databaseNonce;
    }

    private static synchronized void setDatabaseSalt(String databaseSalt) {
        KeyProperty.databaseSalt = databaseSalt;
    }

    public static String getDatabasePublicKey() {
        return databasePublicKey;
    }

    private static synchronized void setDatabasePublicKey(String databasePublicKey) {
        KeyProperty.databasePublicKey = databasePublicKey;
    }

    public static String getDatabasePrivateKey() {
        return databasePrivateKey;
    }

    private static synchronized void setDatabasePrivateKey(String databasePrivateKey) {
        KeyProperty.databasePrivateKey = databasePrivateKey;
    }

    public static String getDatabaseNonce() {
        return databaseNonce;
    }

    public static String getDatabaseSalt() {
        return databaseSalt;
    }
}
