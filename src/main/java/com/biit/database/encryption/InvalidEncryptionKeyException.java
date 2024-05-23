package com.biit.database.encryption;

public class InvalidEncryptionKeyException extends RuntimeException {

    public InvalidEncryptionKeyException(Throwable e) {
        super(e);
    }

    public InvalidEncryptionKeyException(String message) {
        super(message);
    }
}
