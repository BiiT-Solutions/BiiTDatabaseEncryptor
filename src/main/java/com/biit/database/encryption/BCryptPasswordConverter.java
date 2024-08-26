package com.biit.database.encryption;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.regex.Pattern;


@Converter
public class BCryptPasswordConverter implements AttributeConverter<String, String> {
    //From org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
    private static final Pattern BCRYPT_PATTERN = Pattern.compile("\\A\\$2(a|y|b)?\\$(\\d\\d)\\$[./0-9A-Za-z]{53}");

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) {
            return null;
        }
        //If password is encoded, do not encode it again!
        if (BCRYPT_PATTERN.matcher(attribute).matches()) {
            return attribute;
        }
        return getEncoder().encode(attribute);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        //BCrypt algorithm does not allow converting back the values. Return bcrypt hash.
        return dbData;
    }

    private BCryptPasswordEncoder getEncoder() {
        if (encoder == null) {
            encoder = new BCryptPasswordEncoder();
        }
        return encoder;
    }
}
