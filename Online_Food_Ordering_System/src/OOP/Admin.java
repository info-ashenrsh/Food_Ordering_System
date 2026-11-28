package OOP;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Admin {
         final String username;
         final String passwordHash;
         Admin(String username, String password) {
            this.username = username;
            passwordHash = hash(password);
        }
         boolean login(String enteredUsername, String password) {
            return username.equals(enteredUsername) && passwordHash.equals(hash(password));
        }
         static String hash(String text) {
            try {
                byte[] bytes = MessageDigest.getInstance("SHA-256")
                        .digest(text.getBytes(StandardCharsets.UTF_8));
                StringBuilder result = new StringBuilder();
                for (byte value : bytes) result.append(String.format("%02x", value));
                return result.toString();
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException("SHA-256 is unavailable", e);
            }
        }
    }
