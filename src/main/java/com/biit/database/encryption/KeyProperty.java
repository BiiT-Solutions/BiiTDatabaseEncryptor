package com.biit.database.encryption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KeyProperty {

    private static String databaseEncryptionKey;
    private static String databasePublicKey;
    private static String databasePrivateKey;

    public KeyProperty(@Value("${database.encryption.key:#{null}}") String databaseEncryptionKey,
                       @Value("${encryption.key:#{null}}") String encryptionKey,
                       @Value("${database.public.key:#{null}}") String databasePublicKey,
                       @Value("${database.private.key:#{null}}") String databasePrivateKey) {
        setDatabaseEncryptionKey(databaseEncryptionKey);
        if (encryptionKey != null && databaseEncryptionKey == null) {
            setDatabaseEncryptionKey(encryptionKey);
        }
        setDatabasePublicKey(databasePublicKey);
        setDatabasePrivateKey(databasePrivateKey);
    }

    public static String getDatabaseEncryptionKey() {
        return databaseEncryptionKey;
    }

    private static synchronized void setDatabaseEncryptionKey(String databaseEncryptionKey) {
        KeyProperty.databaseEncryptionKey = databaseEncryptionKey;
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
}
