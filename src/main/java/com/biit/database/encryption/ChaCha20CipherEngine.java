package com.biit.database.encryption;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.ChaCha20ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import static com.biit.database.encryption.KeyProperty.getDatabaseEncryptionKey;

public class ChaCha20CipherEngine {

    private static final String ENCRYPT_ALGORITHM = "ChaCha20";
    private static final int KEY_LENGTH_IN_BYTES = 32;
    private static final int NONCE_LENGTH_IN_BYTES = 12;
    private static final int COUNTER = 1;

    private static SecretKey getKey(String key) throws NoSuchAlgorithmException {
        if (key == null || key.getBytes(StandardCharsets.UTF_8).length < KEY_LENGTH_IN_BYTES) {
            throw new InvalidEncryptionKeyException("Key must have a length of 32 bytes.");
        }
        final byte[] bytes = Arrays.copyOfRange(key.getBytes(StandardCharsets.UTF_8), 0, KEY_LENGTH_IN_BYTES);
        return new SecretKeySpec(bytes, 0, bytes.length, ENCRYPT_ALGORITHM);
    }

    // 96-bit nonce (12 bytes)
    private static byte[] getNonce() {
        final String nonce = KeyProperty.getDatabaseNonce();

        if (nonce == null || nonce.getBytes(StandardCharsets.UTF_8).length < NONCE_LENGTH_IN_BYTES) {
            throw new InvalidEncryptionKeyException("Key must have a length of " + NONCE_LENGTH_IN_BYTES + " bytes.");
        }

        return Arrays.copyOfRange(nonce.getBytes(StandardCharsets.UTF_8), 0, NONCE_LENGTH_IN_BYTES);
    }

    public byte[] encrypt(byte[] pText) {
        return encrypt(pText, getDatabaseEncryptionKey());
    }

    public byte[] decrypt(byte[] pText) {
        return decrypt(pText, getDatabaseEncryptionKey());
    }


    public byte[] encrypt(byte[] pText, String key) {
        try {
            final Cipher cipher = Cipher.getInstance(ENCRYPT_ALGORITHM);
            final ChaCha20ParameterSpec param = new ChaCha20ParameterSpec(getNonce(), COUNTER);
            cipher.init(Cipher.ENCRYPT_MODE, getKey(key), param);
            return cipher.doFinal(pText);
        } catch (InvalidEncryptionException | GeneralSecurityException e) {
            throw new InvalidEncryptionException(e);
        }
    }

    public byte[] decrypt(byte[] cText, String key) {
        try {
            final Cipher cipher = Cipher.getInstance(ENCRYPT_ALGORITHM);
            final ChaCha20ParameterSpec param = new ChaCha20ParameterSpec(getNonce(), COUNTER);
            cipher.init(Cipher.DECRYPT_MODE, getKey(key), param);
            return cipher.doFinal(cText);
        } catch (InvalidEncryptionException | GeneralSecurityException e) {
            throw new InvalidEncryptionException(e);
        }
    }
}
