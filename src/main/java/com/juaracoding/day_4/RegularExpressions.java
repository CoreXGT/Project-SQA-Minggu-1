package com.juaracoding.day_4;

public class RegularExpressions {
    public static void main(String[] args) {
        // 1. Validasi Email Standar
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        String testEmail = "sdet.engineer@juaracoding.com";
        System.out.println("Email Valid? " + testEmail.matches(emailRegex));

        // 2. Validasi Nomor HP Indonesia (08xx atau +628xx atau 628xx)
        String phoneRegex = "^(\\+62|62|0)8[1-9][0-9]{7,10}$";
        String testPhone = "+6281234567890";
        System.out.println("No HP Valid? " + testPhone.matches(phoneRegex));

        // 3. Validasi Format Tanggal ISO (YYYY-MM-DD)
        String dateRegex = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$";
        String testDate = "2026-10-08";
        System.out.println("Format Tanggal Valid? " + testDate.matches(dateRegex));
    }
}
