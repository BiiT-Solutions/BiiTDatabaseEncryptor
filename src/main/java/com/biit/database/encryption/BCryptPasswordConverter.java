package com.biit.database.encryption;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@Converter
public class BCryptPasswordConverter implements AttributeConverter<String, String> {

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) {
            return null;
        }
        return getEncoder().encode(attribute);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        //BCrypt algorithm does not allow to convert back the values. Return bcrypt hash.
        return dbData;
    }

    private BCryptPasswordEncoder getEncoder() {
        if (encoder == null) {
            encoder = new BCryptPasswordEncoder();
        }
        return encoder;
    }
}
