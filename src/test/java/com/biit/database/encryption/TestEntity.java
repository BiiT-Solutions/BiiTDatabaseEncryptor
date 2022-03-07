package com.biit.database.encryption;

import javax.persistence.*;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

@Entity
public class TestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //    @Convert(converter = StringCryptoConverter.class)
    private String stringColumn;

    //    @Convert(converter = IntegerCryptoConverter.class)
    private Integer intColumn;

    //    @Convert(converter = LongCryptoConverter.class)
    private Long longColumn;

    //    @Convert(converter = DoubleCryptoConverter.class)
    private Double doubleColumn;

    //    @Convert(converter = ByteArrayCryptoConverter.class)
    private byte[] bytesColumn;

    //    @Convert(converter = LocalDateCryptoConverter.class)
    private LocalDate localDateColumn;

    //    @Convert(converter = LocalDateTimeAttributeConverter.class)
    private LocalDateTime localDateTimeColumn;

    //    @Convert(converter = TimestampCryptoConverter.class)
    private Timestamp timestampColumn;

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
        setBytesColumn(generateRandomString().getBytes(StandardCharsets.UTF_8));
        setLocalDateColumn(LocalDate.now());
        setLocalDateTimeColumn(LocalDateTime.now());
        setTimestampColumn(new Timestamp(System.currentTimeMillis()));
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

    public Timestamp getTimestampColumn() {
        return timestampColumn;
    }

    public void setTimestampColumn(Timestamp timestampColumn) {
        this.timestampColumn = timestampColumn;
    }

    private String generateRandomString() {
        int leftLimit = 48; // numeral '0'
        int rightLimit = 122; // letter 'z'
        int targetStringLength = 10;
        Random random = new Random();

        return random.ints(leftLimit, rightLimit + 1)
                .filter(i -> (i <= 57 || i >= 65) && (i <= 90 || i >= 97))
                .limit(targetStringLength)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TestEntity that = (TestEntity) o;
        return Objects.equals(stringColumn, that.stringColumn) && Objects.equals(intColumn, that.intColumn) &&
                Objects.equals(longColumn, that.longColumn) && Objects.equals(doubleColumn, that.doubleColumn) &&
                Arrays.equals(bytesColumn, that.bytesColumn) && Objects.equals(localDateColumn, that.localDateColumn) &&
                Objects.equals(localDateTimeColumn, that.localDateTimeColumn) && Objects.equals(timestampColumn, that.timestampColumn);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(stringColumn, intColumn, longColumn, doubleColumn, localDateColumn, localDateTimeColumn, timestampColumn);
        result = 31 * result + Arrays.hashCode(bytesColumn);
        return result;
    }

    @Override
    public String toString() {
        return getIntColumn().toString();
    }
}
