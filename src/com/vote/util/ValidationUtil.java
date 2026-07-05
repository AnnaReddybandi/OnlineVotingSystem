package com.vote.util;

public class ValidationUtil {

    public static boolean isPasswordValid(String password) {
        return password.matches("^(?=.*[A-Za-z])(?=.*\\d).{6,}$");
    }
}