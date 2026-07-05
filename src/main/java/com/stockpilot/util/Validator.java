package com.stockpilot.util;

public class Validator {

    private Validator() {
    }

    public static boolean isValidSku(String sku) {
        return sku.matches("^[A-Z]{3}-\\d{4}$");
    }

    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("^0\\d{9}$");
    }
}