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

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class KeyProperty {

    private static String databaseEncryptionKey;
    private static String databasePublicKey;
    private static String databasePrivateKey;

    private final String readDatabaseEncryptionKey;

    public KeyProperty(@Value("${database.encryption.key:#{null}}") String databaseEncryptionKey,
                       @Value("${encryption.key:#{null}}") String encryptionKey,
                       @Value("${database.public.key:#{null}}") String databasePublicKey,
                       @Value("${database.private.key:#{null}}") String databasePrivateKey) {
        setDatabaseEncryptionKey(databaseEncryptionKey);
        if (encryptionKey != null) {
            setDatabaseEncryptionKey(encryptionKey);
        }
        setDatabasePublicKey(databasePublicKey);
        setDatabasePrivateKey(databasePrivateKey);
        this.readDatabaseEncryptionKey = databaseEncryptionKey;
    }

    private static synchronized void setDatabaseEncryptionKey(String databaseEncryptionKey) {
        KeyProperty.databaseEncryptionKey = databaseEncryptionKey;
    }

    private static synchronized void setDatabasePublicKey(String databasePublicKey) {
        KeyProperty.databasePublicKey = databasePublicKey;
    }

    private static synchronized void setDatabasePrivateKey(String databasePrivateKey) {
        KeyProperty.databasePrivateKey = databasePrivateKey;
    }

    public static String getDatabaseEncryptionKey() {
        return databaseEncryptionKey;
    }

    public static String getDatabasePublicKey() {
        return databasePublicKey;
    }

    public static String getDatabasePrivateKey() {
        return databasePrivateKey;
    }

    public String getReadDatabaseEncryptionKey() {
        return readDatabaseEncryptionKey;
    }
}
