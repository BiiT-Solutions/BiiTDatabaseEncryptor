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

import java.time.LocalTime;
import java.time.format.DateTimeParseException;

@Converter(autoApply = true)
public class LocalTimeCryptoConverter extends AbstractCryptoConverter<LocalTime> implements AttributeConverter<LocalTime, String> {

    @Override
    protected boolean isNotNullOrEmpty(LocalTime attribute) {
        return attribute != null;
    }

    @Override
    protected LocalTime stringToEntityAttribute(String dbData) {
        try {
            return (dbData == null || dbData.isEmpty()) ? null : LocalTime.parse(dbData);
        } catch (DateTimeParseException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid LocalTime value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(LocalTime attribute) {
        return attribute == null ? null : String.valueOf(attribute);
    }
}
