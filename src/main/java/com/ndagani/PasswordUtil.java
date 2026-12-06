
package com.ndagani;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtil {

    public static boolean verifyPassword(
            String password, String storedHash) {

        try {
            String[] parts = storedHash.split("\\$");

            if (parts.length != 4
                    || !parts[0].equals("pbkdf2_sha256")) {
                return false;
            }

            int iterations = Integer.parseInt(parts[1]);

            // Django PBKDF2 format stores the salt as plain text.
            byte[] salt = parts[2].getBytes(StandardCharsets.UTF_8);

            byte[] expectedHash =
                    Base64.getDecoder().decode(parts[3]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iterations,
                    expectedHash.length * 8
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256");

            byte[] actualHash =
                    factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(actualHash, expectedHash);

        } catch (Exception e) {
            return false;
        }
    }
}
