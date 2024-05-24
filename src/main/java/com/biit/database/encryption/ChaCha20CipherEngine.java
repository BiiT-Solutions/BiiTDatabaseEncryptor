package com.biit.database.encryption;

import com.biit.database.encryption.logger.EncryptorLogger;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.ChaCha20ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;

import static com.biit.database.encryption.KeyProperty.getEncryptionKey;

public class ChaCha20CipherEngine implements ICipherEngine {

    private static final String CIPHER_INSTANCE_NAME = "ChaCha20";
    private static final int KEY_LENGTH_IN_BYTES = 32;
    private static final int NONCE_LENGTH_IN_BYTES = 12;
    private static final int COUNTER = 1;
    private Cipher cipher;

    private static SecretKey getKey(String key) throws NoSuchAlgorithmException {
        if (key == null || key.isBlank()) {
            throw new InvalidEncryptionKeyException("Key must have a length of " + KEY_LENGTH_IN_BYTES + " bytes.");
        }
        while (key.getBytes(StandardCharsets.UTF_8).length < KEY_LENGTH_IN_BYTES) {
            key += key;
        }
        final byte[] bytes = Arrays.copyOfRange(key.getBytes(StandardCharsets.UTF_8), 0, KEY_LENGTH_IN_BYTES);
        return new SecretKeySpec(bytes, 0, bytes.length, CIPHER_INSTANCE_NAME);
    }

    // 96-bit nonce (12 bytes)
    private static byte[] getNonce() {
        String nonce = KeyProperty.getNonce();
        if (nonce == null || nonce.isBlank()) {
            throw new InvalidEncryptionKeyException("Nonce must have a length of " + NONCE_LENGTH_IN_BYTES + " bytes.");
        }
        while (nonce.getBytes(StandardCharsets.UTF_8).length < NONCE_LENGTH_IN_BYTES) {
            nonce += nonce;
        }

        return Arrays.copyOfRange(nonce.getBytes(StandardCharsets.UTF_8), 0, NONCE_LENGTH_IN_BYTES);
    }

    @Override
    public String encrypt(String pText) {
        return encrypt(pText, getEncryptionKey());
    }

    @Override
    public String decrypt(String pText) {
        return decrypt(pText, getEncryptionKey());
    }

    @Override
    public synchronized String encrypt(String input, String key) {
        try {
            final Cipher cipher = Cipher.getInstance(CIPHER_INSTANCE_NAME);
            final ChaCha20ParameterSpec param = new ChaCha20ParameterSpec(getNonce(), COUNTER);
            cipher.init(Cipher.ENCRYPT_MODE, getKey(key), param);
            final String encodedValue = Base64.getEncoder().encodeToString(cipher.doFinal(input.getBytes(StandardCharsets.UTF_8)));
            EncryptorLogger.debug(this.getClass().getName(), "Encrypted value for '{}' is '{}'.", input, encodedValue);
            return encodedValue;
        } catch (InvalidEncryptionException | GeneralSecurityException e) {
            throw new InvalidEncryptionException(e);
        }
    }

    @Override
    public String decrypt(String encrypted, String key) {
        try {
            final Cipher cipher = Cipher.getInstance(CIPHER_INSTANCE_NAME);
            final ChaCha20ParameterSpec param = new ChaCha20ParameterSpec(getNonce(), COUNTER);
            cipher.init(Cipher.DECRYPT_MODE, getKey(key), param);
            final byte[] encryptedBytes = Base64.getDecoder().decode(encrypted.getBytes(StandardCharsets.UTF_8));
            final byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
            final String decrypted = new String(decryptedBytes, StandardCharsets.UTF_8);
            EncryptorLogger.debug(this.getClass().getName(), "Decrypted value for '{}' is '{}'.", encrypted, decrypted);
            return decrypted;
        } catch (InvalidEncryptionException | GeneralSecurityException e) {
            throw new InvalidEncryptionException(e);
        }
    }

}
