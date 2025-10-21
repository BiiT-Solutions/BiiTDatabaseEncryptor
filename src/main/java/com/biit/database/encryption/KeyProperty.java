package com.biit.database.encryption;

/*-
 * #%L
 * Database Encryptor
 * %%
 * Copyright (C) 2021 - 2025 BiiT Sourcing Solutions S.L.
 * %%
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * #L%
 */

import com.biit.database.encryption.logger.EncryptorLogger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@Component
public class KeyProperty {

    private static String encryptionKey;
    private static String publicKey;
    private static String privateKey;
    private static String nonce;
    private static String salt;

    private static boolean read = false;

    public KeyProperty(@Value("${database.encryption.key:#{null}}") String databaseEncryptionKey,
                       @Value("${database.encryption.salt:#{null}}") String salt,
                       @Value("${database.public.key:#{null}}") String publicKey,
                       @Value("${database.private.key:#{null}}") String privateKey,
                       @Value("${database.nonce:#{null}}") String nonce,
                       @Value("${encryption.key:#{null}}") String encryptionKey,
                       @Value("${encryption.salt:#{null}}") String encryptionSalt,
                       @Value("${encryption.nonce:#{null}}") String encryptionNonce) {
        setEncryptionKey(databaseEncryptionKey);
        if (encryptionKey != null && databaseEncryptionKey == null) {
            setEncryptionKey(encryptionKey);
        }
        setPublicKey(publicKey);
        setPrivateKey(privateKey);
        setNonce(nonce);
        setSalt(salt);
        if (encryptionSalt != null && salt == null) {
            setEncryptionKey(encryptionSalt);
        }
        if (encryptionNonce != null && nonce == null) {
            setNonce(encryptionNonce);
        }
        read = true;
    }

    public static String getEncryptionKey() {
        if (read) {
            return encryptionKey;
        }
        final Properties properties = new Properties();
        try (InputStream is = KeyProperty.class.getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(is);
        } catch (IOException ignore) {

        } finally {
            read = true;
        }
        encryptionKey = properties.getProperty("database.encryption.key");
        if (encryptionKey != null && !encryptionKey.isBlank()) {
            return encryptionKey;
        }
        encryptionKey = properties.getProperty("encryption.key");
        if (encryptionKey != null && !encryptionKey.isBlank()) {
            return encryptionKey;
        }
        encryptionKey = "";
        return encryptionKey;
    }

    @Deprecated
    public static String getDatabaseEncryptionKey() {
        return encryptionKey;
    }

    private static synchronized void setEncryptionKey(String encryptionKey) {
        EncryptorLogger.debug(KeyProperty.class.getName(), "Using '{}' as key", encryptionKey);
        KeyProperty.encryptionKey = encryptionKey;
    }

    private static synchronized void setNonce(String nonce) {
        EncryptorLogger.debug(KeyProperty.class.getName(), "Using '{}' as nonce", nonce);
        KeyProperty.nonce = nonce;
    }

    private static synchronized void setSalt(String salt) {
        EncryptorLogger.debug(KeyProperty.class.getName(), "Using '{}' as salt", salt);
        KeyProperty.salt = salt;
    }

    public static String getPublicKey() {
        return publicKey;
    }

    private static synchronized void setPublicKey(String publicKey) {
        KeyProperty.publicKey = publicKey;
    }

    public static String getPrivateKey() {
        return privateKey;
    }

    private static synchronized void setPrivateKey(String privateKey) {
        KeyProperty.privateKey = privateKey;
    }

    public static String getNonce() {
        return nonce;
    }

    public static String getSalt() {
        return salt;
    }
}
