package com.juaracoding.day_4;

public class SanitasiPemotonganTeks {
    public static void main(String[] args) {
        // 1. Menghilangkan spasi liar dari teks UI
        String rawHeader = " Selamat Datang di Portal Pembayaran \n ";
        String cleanHeader = rawHeader.strip(); // Rekomendasi Java 11+ (mendukung unicode whitespace)
        System.out.println("Clean Header: [" + cleanHeader + "]");

        // 2. Substring untuk mengambil Nomor Invoice
        String invoiceText = "Nomor Transaksi: INV-202610-8891 (Telah Dibayar)";
        int startIndex = invoiceText.indexOf("INV-");
        int endIndex = invoiceText.indexOf(" (");
        String invoiceId = invoiceText.substring(startIndex, endIndex);
        System.out.println("Extracted Invoice ID: " + invoiceId);

        // 3. Split Data Respons CSV
        String csvRow = "TC-101;UserCheckout;PASS;245ms";
        String[] columns = csvRow.split(";");
        System.out.println("Test ID : " + columns[0]);
        System.out.println("Test Name : " + columns[1]);
        System.out.println("Status : " + columns[2]);
        System.out.println("Duration : " + columns[3]);
    }
}
