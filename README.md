# HowTo use this library on an custom entity

Add the dependency on the maven pom.xml

```
        <dependency>
            <groupId>com.biit</groupId>
             <artifactId>database-encryptor</artifactId>
            <version>${database-encryptor.version}</version>
        </dependency>
```

Include the required encryption as a `@Converter` on the entity's parameter:

```
    @Column
    @Convert(converter = StringCryptoConverter.class)
    private String parameter;
```

And finally, remember to set the password in the `application.properties`:

```
database.encryption.key=asd123
```

Note that for using the BCryptPasswordConverter, the next dependency is needed:

```
<dependency>
     <groupId>org.springframework.security</groupId>
     <artifactId>spring-security-crypto</artifactId>
     <scope>provided</scope>
</dependency>
```
