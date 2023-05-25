package com.biit.database.encryption;

public class InvalidEncryptionException extends RuntimeException {

    public InvalidEncryptionException(Throwable e) {
        super(e);
    }

    public InvalidEncryptionException(String message) {
        super(message);
    }
}
