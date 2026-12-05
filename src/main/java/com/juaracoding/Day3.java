package com.juaracoding;

public class Day3 {
    public static void main(String[] args) {
        // for (int i = 0; i < 10; i++) {
        // if (i % 2 == 0) {
        // System.out.print(i + " Genap\n");
        // } else {
        // System.out.print(i + " Ganjil\n");
        // }
        // }
        // for (int i = 1; i <= 10; i++) {
        // System.out.print(i);
        // i++;
        // }

        // String[] browserList = { "Chrome", "Firefox", "Edge", "Safari" };
        // // Membaca setiap elemen browser dari array browserList
        // for (String browser : browserList) {
        // System.out.println("Menjalankan Cross-Browser Test pada: " + browser);
        // }
        // System.out.println(browserList[1]);

        // System.out.println();
        // int httpStatusCode;
        // int attempt = 0;
        // do {
        // attempt++;
        // System.out.println("Mengirim API Request (Attempt #" + attempt + ")...");
        // // Simulasi respons server: sukses 200 pada percobaan ke-2
        // httpStatusCode = (attempt == 2) ? 200 : 503;
        // } while (httpStatusCode != 200 && attempt < 3);
        // System.out.println("Status Akhir: " + httpStatusCode);

        // Dataset Uji: {Username, Password, ExpectedStatusCode, ExpectedMessage}
        // String[][] loginMatrix = {
        // { "sdet.lead@bank.com", "Secret@2026", "200", "LOGIN_SUCCESS" },
        // { "sdet.lead@bank.com", "WrongPassword", "401", "INVALID_CREDENTIALS" },
        // { "", "Secret@2026", "400", "USERNAME_REQUIRED" },
        // { "sdet.lead@bank.com", "", "400", "PASSWORD_REQUIRED" },
        // { "blocked.user@bank.com", "Secret@2026", "403", "ACCOUNT_LOCKED" }
        // };
        // int totalCases = loginMatrix.length;
        // int passCount = 0;
        // int failCount = 0;
        // System.out.println("===============================================================================");
        // System.out.println(" JUARACODING DATA-DRIVEN AUTHENTICATION TEST ENGINE ");
        // System.out.println("===============================================================================");
        // System.out.printf("%-6s | %-22s | %-12s | %-6s | %-6s | %-6s\n", "No",
        // "Username", "Password", "Exp", "Act",
        // "Status");
        // System.out.println("-------------------------------------------------------------------------------");
        // for (int i = 0; i < loginMatrix.length; i++) {
        // String username = loginMatrix[i][0];
        // String password = loginMatrix[i][1];
        // String expectedStatus = loginMatrix[i][2];
        // // Simulasi Logika Backend Mocking
        // String actualStatus;
        // if (username.isEmpty()) {
        // actualStatus = "400";
        // } else if (password.isEmpty()) {
        // actualStatus = "400";
        // } else if (username.equals("blocked.user@bank.com")) {
        // actualStatus = "403";
        // } else if (username.equals("sdet.lead@bank.com") &&
        // password.equals("Secret@2026")) {
        // actualStatus = "200";
        // } else {
        // actualStatus = "401";
        // }
        // // Validasi Assertion
        // boolean isPass = actualStatus.equals(expectedStatus);
        // String testResult = isPass ? "PASS" : "FAIL";
        // if (isPass) {
        // passCount++;
        // } else {
        // failCount++;
        // }
        // String maskedPass = password.isEmpty() ? "<EMPTY>" : "********";
        // String displayUser = username.isEmpty() ? "<EMPTY>" : username;
        // System.out.printf("TC-%02d | %-22s | %-12s | %-6s | %-6s | %-6s\n", (i + 1),
        // displayUser, maskedPass,
        // expectedStatus, actualStatus, testResult);
        // }
        // System.out.println("===============================================================================");
        // System.out.println("RINGKASAN EKSEKUSI PENGUJIAN:");
        // System.out.println("Total Test Executed : " + totalCases);
        // System.out.println("Passed Cases : " + passCount + " (" + ((passCount *
        // 100) / totalCases) + "%)");
        // System.out.println("Failed Cases : " + failCount);
        // System.out
        // .println("Final Suite Status : " + (failCount == 0 ? "PASSED (READY TO
        // RELEASE)" : "FAILED (BLOCKED)"));
        // System.out.println("===============================================================================");

        // int[] latencies = { 120, 250, 430, 180 };

        // System.out.println(latencies.size);

        // System.out.println(latencies.length);

        // System.out.println(latencies.count);

        // System.out.println(latencies.length);

        int indexTermahal = 2;
        long[] hargaSatuan = { 14500000, 850000, 250000, 350000, 2100000 };
        int i = 0;
        // Cari barang paling mahal (berdasarkan harga satuan) yang berhasil dibeli
        if (indexTermahal == -1 || hargaSatuan[i] > hargaSatuan[indexTermahal]) {
            // indexTermahal = i;
        }
        System.out.println(indexTermahal + "||" + hargaSatuan[i] + ">" + hargaSatuan[indexTermahal]);
    }
}
