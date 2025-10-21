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


import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.security.SecureRandom;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

@Entity
@Table(name = "test_entity")
public class TestEntity {
    private static final String STRING_CHARACTERS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int STRING_LENGTH = 1000;
    private static final int BYTES_LENGTH = 1000;
    private static final SecureRandom random = new SecureRandom();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Convert(converter = StringCryptoConverter.class)
    @Column(length = 4 * STRING_LENGTH, nullable = false)
    private String stringColumn;

    @Column(nullable = false)
    @Convert(converter = IntegerCryptoConverter.class)
    private Integer intColumn;

    @Column(nullable = false)
    @Convert(converter = LongCryptoConverter.class)
    private Long longColumn;

    @Column(nullable = false)
    @Convert(converter = DoubleCryptoConverter.class)
    private Double doubleColumn;

    @Convert(converter = ByteArrayCryptoConverter.class)
    @Column(length = 4 * STRING_LENGTH, nullable = false)
    private byte[] bytesColumn;

    @Column(nullable = false)
    @Convert(converter = LocalDateCryptoConverter.class)
    private LocalDate localDateColumn;

    @Column(nullable = false)
    @Convert(converter = LocalDateTimeCryptoConverter.class)
    private LocalDateTime localDateTimeColumn;

    @Column(nullable = false)
    @Convert(converter = LocalTimeCryptoConverter.class)
    private LocalTime localTimeColumn;

    @Column(nullable = false)
    @Convert(converter = TimestampCryptoConverter.class)
    private Timestamp timestampColumn;

    @Column(nullable = false)
    @Convert(converter = BooleanCryptoConverter.class)
    private Boolean booleanColumn;

    @Column(nullable = false)
    @Convert(converter = UUIDCryptoConverter.class)
    private UUID uuidColumn;

    @Column(nullable = false)
    @Convert(converter = StringMapCryptoConverter.class)
    private Map<String, String> stringMap;

    public TestEntity() {

    }

    public static TestEntity newEntity() {
        TestEntity randomEntity = new TestEntity();
        randomEntity.setData();
        return randomEntity;
    }

    public void setData() {
        setStringColumn(generateRandomString());
        setIntColumn(generateRandomInteger());
        setLongColumn(generateRandomLong());
        setDoubleColumn(generateRandomDouble());
        setBytesColumn(generateRandomBytes());
        setLocalDateColumn(LocalDate.now());
        setLocalDateTimeColumn(LocalDateTime.now());
        setLocalTimeColumn(LocalTime.now());
        setTimestampColumn(new Timestamp(System.currentTimeMillis()));
        setBooleanColumn(generateRandomBoolean());
        setUuidColumn(UUID.randomUUID());
        setStringMap(generateRandomStringMap());
    }

    public Long getId() {
        return id;
    }

    public String getStringColumn() {
        return stringColumn;
    }

    public void setStringColumn(String stringColumn) {
        this.stringColumn = stringColumn;
    }

    public Integer getIntColumn() {
        return intColumn;
    }

    public void setIntColumn(Integer intColumn) {
        this.intColumn = intColumn;
    }

    public Long getLongColumn() {
        return longColumn;
    }

    public void setLongColumn(Long longColumn) {
        this.longColumn = longColumn;
    }

    public Double getDoubleColumn() {
        return doubleColumn;
    }

    public void setDoubleColumn(Double doubleColumn) {
        this.doubleColumn = doubleColumn;
    }

    public byte[] getBytesColumn() {
        return bytesColumn;
    }

    public void setBytesColumn(byte[] bytesColumn) {
        this.bytesColumn = bytesColumn;
    }

    public LocalDate getLocalDateColumn() {
        return localDateColumn;
    }

    public void setLocalDateColumn(LocalDate localDateColumn) {
        this.localDateColumn = localDateColumn;
    }

    public LocalDateTime getLocalDateTimeColumn() {
        return localDateTimeColumn;
    }

    public void setLocalDateTimeColumn(LocalDateTime localDateTimeColumn) {
        this.localDateTimeColumn = localDateTimeColumn;
    }

    public LocalTime getLocalTimeColumn() {
        return localTimeColumn;
    }

    public void setLocalTimeColumn(LocalTime localTimeColumn) {
        this.localTimeColumn = localTimeColumn;
    }

    public Timestamp getTimestampColumn() {
        return timestampColumn;
    }

    public void setTimestampColumn(Timestamp timestampColumn) {
        this.timestampColumn = timestampColumn;
    }

    public Boolean getBooleanColumn() {
        return booleanColumn;
    }

    public void setBooleanColumn(Boolean booleanColumn) {
        this.booleanColumn = booleanColumn;
    }

    public UUID getUuidColumn() {
        return uuidColumn;
    }

    public void setUuidColumn(UUID uuidColumn) {
        this.uuidColumn = uuidColumn;
    }

    private String generateRandomString() {
        return generateRandomString(STRING_LENGTH);
    }

    private String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(STRING_CHARACTERS.charAt(random.nextInt(STRING_CHARACTERS.length())));
        }
        return sb.toString();
    }

    private byte[] generateRandomBytes() {
        byte[] b = new byte[BYTES_LENGTH];
        random.nextBytes(b);
        return b;
    }

    private long generateRandomLong() {
        return new Random().nextLong();
    }

    public Integer generateRandomInteger() {
        return new Random().nextInt();
    }

    public Double generateRandomDouble() {
        return new Random().nextDouble();
    }

    public Boolean generateRandomBoolean() {
        return new Random().nextBoolean();
    }

    private Map<String, String> generateRandomStringMap() {
        final int numberOfElements = new Random().nextInt(1, 5);
        final Map<String, String> stringMap = new HashMap<>();
        for (int i = 0; i < numberOfElements; i++) {
            stringMap.put(String.valueOf(i), generateRandomString(20));
        }
        return stringMap;
    }

    public Map<String, String> getStringMap() {
        return stringMap;
    }

    public void setStringMap(Map<String, String> stringMap) {
        this.stringMap = stringMap;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TestEntity that = (TestEntity) o;
        return Objects.equals(stringColumn, that.stringColumn) && Objects.equals(intColumn, that.intColumn)
                && Objects.equals(longColumn, that.longColumn) && Objects.equals(doubleColumn, that.doubleColumn)
                && Arrays.equals(bytesColumn, that.bytesColumn) && Objects.equals(localDateColumn, that.localDateColumn)
                && Objects.equals(localDateTimeColumn, that.localDateTimeColumn) && Objects.equals(timestampColumn, that.timestampColumn)
                && Objects.equals(uuidColumn, that.uuidColumn)
                && Objects.equals(booleanColumn, that.booleanColumn)
                && Objects.equals(getStringMap(), that.getStringMap());
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(stringColumn, intColumn, longColumn, doubleColumn, localDateColumn, localDateTimeColumn,
                timestampColumn, booleanColumn, uuidColumn, getStringMap());
        result = 31 * result + Arrays.hashCode(bytesColumn);
        return result;
    }

    @Override
    public String toString() {
        return getIntColumn().toString();
    }
}
