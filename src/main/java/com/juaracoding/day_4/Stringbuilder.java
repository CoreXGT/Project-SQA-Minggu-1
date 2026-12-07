package com.juaracoding.day_4;

public class Stringbuilder {
    // Penggunaan StringBuilder untuk membangun Log Uji Efisien
    StringBuilder testLog = new StringBuilder();
    String finalLog;

    public Stringbuilder() {
        testLog.append("[INFO] Step 1: Buka Halaman Checkout\n");
        testLog.append("[INFO] Step 2: Input Data Pengiriman\n");
        testLog.append("[INFO] Step 3: Klik Tombol Bayar Sekarang\n");
        finalLog = testLog.toString();
    }

    public static void main(String[] args) {
        Stringbuilder sb = new Stringbuilder();
        System.out.println(sb.finalLog);
    }
}
