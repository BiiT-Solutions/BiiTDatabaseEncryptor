package com.biit.database.encryption;

public interface ICipherEngine {

    String encrypt(String input) throws InvalidEncryptionException;

    String encrypt(String input, String password) throws InvalidEncryptionException;

    String decrypt(String encrypted) throws InvalidEncryptionException;

    String decrypt(String encrypted, String password) throws InvalidEncryptionException;
}
