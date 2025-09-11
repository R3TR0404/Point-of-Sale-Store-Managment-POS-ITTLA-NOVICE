package com.miempresa.posbackend.util;

public class Validator {
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}