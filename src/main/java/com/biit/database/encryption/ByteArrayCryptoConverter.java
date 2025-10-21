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
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Converter(autoApply = true)
public class ByteArrayCryptoConverter extends AbstractCryptoConverter<byte[]>
        implements AttributeConverter<byte[], String> {


    @Override
    protected boolean isNotNullOrEmpty(byte[] attribute) {
        return attribute != null && attribute.length != 0;
    }

    @Override
    protected byte[] stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : Base64.getDecoder().decode(dbData.getBytes(StandardCharsets.UTF_8));
        } catch (IllegalArgumentException e) {
            EncryptorLogger.errorMessage(this.getClass().getName(), e);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(byte[] attribute) {
        if (attribute != null) {
            return Base64.getEncoder().encodeToString(attribute);
        }
        return null;
    }
}
