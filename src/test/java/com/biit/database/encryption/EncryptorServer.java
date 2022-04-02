package com.biit.database.encryption;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

@SpringBootApplication
@Service
@ComponentScan({"com.biit.cipher", "com.biit.database"})
public class EncryptorServer {
    public static void main(String[] args) {
        SpringApplication.run(EncryptorServer.class, args);
    }
}
