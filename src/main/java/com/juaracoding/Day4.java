package com.juaracoding;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Day4 {
    public static void main(String[] args) {
        // Penggunaan StringBuilder untuk membangun Log Uji Efisien
        // StringBuilder testLog = new StringBuilder();
        // testLog.append("[INFO] Step 1: Buka Halaman Checkout\n");
        // testLog.append("[INFO] Step 2: Input Data Pengiriman\n");
        // testLog.append("[INFO] Step 3: Klik Tombol Bayar Sekarang\n");
        // String finalLog = testLog.toString();
        // System.out.println(finalLog);

        // 1. Menghilangkan spasi liar dari teks UI
        // String rawHeader = " Selamat Datang di Portal Pembayaran \n ";
        // String cleanHeader = rawHeader.strip(); // Rekomendasi Java 11+ (mendukung
        // unicode whitespace)
        // System.out.println("Clean Header: [" + cleanHeader + "]");
        // // 2. Substring untuk mengambil Nomor Invoice
        // String invoiceText = "Nomor Transaksi: INV-202610-8891 (Telah Dibayar)";
        // int startIndex = invoiceText.indexOf("INV-");
        // int endIndex = invoiceText.indexOf(" (");
        // String invoiceId = invoiceText.substring(startIndex, endIndex);
        // System.out.println("Extracted Invoice ID: " + invoiceId);
        // // 3. Split Data Respons CSV
        // String csvRow = "TC-101;UserCheckout;PASS;245ms";
        // String[] columns = csvRow.split(";");
        // System.out.println("Test ID : " + columns[0]);
        // System.out.println("Test Name : " + columns[1]);
        // System.out.println("Status : " + columns[2]);
        // System.out.println("Duration : " + columns[3]);

        // String txtPrice = "Rp. 1.500.000";
        // String angka = txtPrice.replaceAll("[^0-9]", ""); // "1500000"
        // int price = Integer.parseInt(angka); // 1500000
        // System.out.println(angka);
        // System.out.println(price);

        // LocalDateTime now = LocalDateTime.now();
          // Pola: TahunBulanTanggal_JamMenitDetik
        // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        // String timestamp = now.format(formatter);
        // String uniqueEmail = "user_test_" + timestamp + "@juaracoding.com";
        // String uniqueInvoice = "INV-" + timestamp;
        // System.out.println("Generated Dynamic Email : " + uniqueEmail);
        // System.out.println("Generated Dynamic Invoice : " + uniqueInvoice);

        
    }
}
