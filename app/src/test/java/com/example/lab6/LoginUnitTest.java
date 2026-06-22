package com.example.lab6;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginUnitTest {

    @Test
    public void validateUsername_isValid() {
        String result = LoginActivity.validate("John", "password123");
        assertEquals("Login successful", result);
    }

    @Test
    public void validateUsername_isInvalid() {
        String result = LoginActivity.validate("", "password123");
        assertEquals("Name is invalid", result);
    }

    @Test
    public void validatePassword_isInvalid() {
        String result = LoginActivity.validate("John", "");
        assertEquals("Password is invalid", result);
    }
}