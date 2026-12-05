package com.juaracoding;

import java.util.Scanner;

public class LoanCalculatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println(" FASTBANK DIGITAL - QA LOAN");
        System.out.println("JuaraCoding SQA Bootcamp 2026");
        System.out.println("=================================================");
        // 1. Input Data Pengajuan Pinjaman
        System.out.print("1. Masukkan ID Pengajuan (Contoh: LOAN-2026-001) : ");
        String loanApplicationId = scanner.nextLine();
        System.out.print("2. Masukkan Nama Lengkap Nasabah (Contoh: Budi Santoso) : ");
        String borrowerName = scanner.nextLine();
        System.out.print("3. Masukkan Pokok Pinjaman (IDR, Contoh: 10000000) : ");
        double principalAmount = scanner.nextDouble();
        System.out.print("4. Masukkan Tenor Pinjaman (bulan, Contoh: 6 atau 12) : ");
        int tenorMonths = scanner.nextInt();
        System.out.print("5. Masukkan Bunga Tahunan (%, Contoh: 12.0) : ");
        double annualInterestRate = scanner.nextDouble();
        System.out.print("6. Masukkan Biaya Provisi Administrasi Awal (%, Contoh: 2.5) : ");
        double provisionFeePercent = scanner.nextDouble();

        // 2. Kalkulasi Matematika
        double provisionFeeAmount = principalAmount * (provisionFeePercent / 100.0);
        double netDisbursedAmount = principalAmount - provisionFeeAmount;
        double monthlyInterestRate = annualInterestRate / 12.0;
        double totalInterestAmount = principalAmount * (annualInterestRate / 100.0) * (tenorMonths / 12.0);
        double totalRepaymentAmount = principalAmount + totalInterestAmount;
        double monthlyInstallment = totalRepaymentAmount / tenorMonths;
        boolean isEligible = principalAmount >= 1_000_000 && principalAmount <= 50_000_000;

        // 3. Tampilkan Laporan Hasil Evaluasi Pinjaman
        System.out.println("\n=================================================");
        System.out.println("HASIL EVALUASI PENGAJUAN PINJAMAN");
        System.out.println("=================================================");
        System.out.println("ID Pengajuan              : " + loanApplicationId);
        System.out.println("Nama Lengkap Nasabah      : " + borrowerName);
        System.out.println("Pokok Pinjaman            : Rp " + String.format("%,.2f", principalAmount));
        System.out.println("Tenor Pinjaman            : " + tenorMonths + " bulan");
        System.out.println("Bunga Tahunan             : " + String.format("%.2f", annualInterestRate) + "%");
        System.out.println("Bunga Bulanan             : " + String.format("%.2f", monthlyInterestRate) + "%");
        System.out.println("Biaya Provisi (" + provisionFeePercent + "%)      : Rp " + String.format("%,.2f", provisionFeeAmount));
        System.out.println("Dana Bersih Diterima      : Rp " + String.format("%,.2f", netDisbursedAmount));
        System.out.println("Total Bunga Selama Tenor  : Rp " + String.format("%,.2f", totalInterestAmount));
        System.out.println("Total Pengembalian        : Rp " + String.format("%,.2f", totalRepaymentAmount));
        System.out.println("Cicilan per Bulan         : Rp " + String.format("%,.2f", monthlyInstallment));
        System.out.println("Status Validasi (Eligible): " + (isEligible ? "ELIGIBLE [PASS]" : "NOT ELIGIBLE [REJECTED]"));
        System.out.println("=================================================");
        scanner.close();
    }
}
