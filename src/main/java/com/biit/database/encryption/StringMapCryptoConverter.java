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

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Converter(autoApply = true)
public class StringMapCryptoConverter extends AbstractCryptoConverter<Map<String, String>> implements AttributeConverter<Map<String, String>, String> {
    private static final String ELEMENTS_SEPARATOR = ",";
    private static final String ELEMENT_LEFT_SEPARATOR = "{";
    private static final String ELEMENT_RIGHT_SEPARATOR = "}";
    private static final String VALUE_SEPARATOR = "=";

    @Override
    protected boolean isNotNullOrEmpty(Map<String, String> attribute) {
        return attribute != null;
    }

    @Override
    protected Map<String, String> stringToEntityAttribute(String dbData) {
        try {
            return Arrays.stream(dbData.split(ELEMENTS_SEPARATOR))
                    .map(entry -> entry.split(VALUE_SEPARATOR))
                    .collect(Collectors.toMap(entry -> entry[0], entry -> entry[1]));
        } catch (NumberFormatException nfe) {
            EncryptorLogger.errorMessage(this.getClass().getName(), "Invalid map value '{}' in database.", dbData);
            return null;
        }
    }

    @Override
    protected String entityAttributeToString(Map<String, String> attribute) {
        return attribute.keySet().stream()
                .map(key -> key + VALUE_SEPARATOR + attribute.get(key))
                .collect(Collectors.joining(ELEMENTS_SEPARATOR, ELEMENT_LEFT_SEPARATOR, ELEMENT_RIGHT_SEPARATOR));
    }
}
