package com.biit.database.encryption;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

@SpringBootApplication
@Service

public class EncryptorServer {
    public static void main(String[] args) {
        SpringApplication.run(EncryptorServer.class, args);
    }
}
