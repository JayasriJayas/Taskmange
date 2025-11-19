package validator;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class UserValidator {

    public void validateNewUser(String username, String email, String password) {
    	if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (password == null || password.length() < 4) {
            throw new IllegalArgumentException("Password too short");
        }
        validateString("username", username, 3, 40);
        validateEmail(email);
        validatePasswordLength(password);
    }

    public void validateLoginFields(String email, String password) {
        validateEmail(email);
        if (password == null || password.isBlank())
            throw new IllegalArgumentException("Password cannot be empty");
    }

    private void validateString(String field, String value, int minLen, int maxLen) {
        if (value == null || value.trim().length() < minLen) {
            throw new IllegalArgumentException(field + " must be at least " + minLen + " characters");
        }
        if (value.trim().length() > maxLen) {
            throw new IllegalArgumentException(field + " must be max " + maxLen + " characters");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    private void validatePasswordLength(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be >= 6 characters");
        }
    }

    public String hashPassword(String plain) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(plain.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) {
            	sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } 
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not supported");
        }
    }
}
