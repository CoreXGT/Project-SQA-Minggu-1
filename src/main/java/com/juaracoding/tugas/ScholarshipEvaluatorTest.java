package com.juaracoding.tugas;

import java.util.Scanner;

public class ScholarshipEvaluatorTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Input
        System.out.print("Masukkan ID Pendaftar          : ");
        String applicantId = scanner.nextLine().trim();
        System.out.print("Masukkan Nama Lengkap          : ");
        String applicantName = scanner.nextLine().trim();
        System.out.print("Pendidikan (SMK/D3/S1/S2)      : ");
        String educationLevel = scanner.nextLine().trim().toUpperCase();

        if (educationLevel.equalsIgnoreCase("SMK")
                || educationLevel.equalsIgnoreCase("D3")
                || educationLevel.equalsIgnoreCase("S1")
                || educationLevel.equalsIgnoreCase("S2")) {
            System.out.println("Input valid: " + educationLevel);
        } else {
            System.out.println("Input tidak valid!");
        }

        System.out.print("Skor Tes Logika (0.0 - 100.0)  : ");
        double logicScore = scanner.nextDouble();
        System.out.print("Skor Tes Coding (0.0 - 100.0)  : ");
        double codingScore = scanner.nextDouble();
        System.out.print("Dokumen lengkap? (true/false)  : ");
        boolean hasCompletedDocuments = scanner.nextBoolean();
        System.out.print("Pengalaman kerja (tahun)       : ");
        int yearsOfExperience = scanner.nextInt();

        // 2. Kalkulasi
        double finalScore = (logicScore * 0.40) + (codingScore * 0.60);

        String grade;
        if (finalScore >= 85.0) {
            grade = "A (EXCELLENT)";
        } else if (finalScore >= 75.0) {
            grade = "B (GOOD)";
        } else if (finalScore >= 65.0) {
            grade = "C (SATISFACTORY)";
        } else {
            grade = "D (UNQUALIFIED)";
        }

        String eligibility;
        if (!hasCompletedDocuments) {
            eligibility = "REJECTED (Dokumen Administrasi Tidak Lengkap)";
        } else if (finalScore >= 85.0) {
            eligibility = "FULL_SCHOLARSHIP_100% (Beasiswa Penuh Bebas Biaya)";
        } else if (finalScore >= 75.0) {
            if (yearsOfExperience >= 1) {
                eligibility = "PARTIAL_SCHOLARSHIP_75%";
            } else if (yearsOfExperience == 0) {
                eligibility = "PARTIAL_SCHOLARSHIP_50%";
            } else {
                eligibility = "TIDAK MENDAPAT BEASISWA";
            }
        } else {
            eligibility = "REGULAR_ADMISSION (Tidak Mendapatkan Beasiswa)";
        }

        String testStatus = eligibility.contains("SCHOLARSHIP")
                ? "PASS [QUALIFIED]"
                : "FAIL [NOT QUALIFIED]";

        // 3. Output
        String line = "=================================================";
        String sep = "-------------------------------------------------";
        System.out.println();
        System.out.println(line);
        System.out.println("JUARACODING - SCHOLARSHIP QUALIFICATION ENGINE");
        System.out.println("Bootcamp SQA Automation 2026");
        System.out.println(line);
        System.out.println("ID Pendaftar       : " + applicantId);
        System.out.println("Nama Lengkap       : " + applicantName);
        System.out.println("Pendidikan Terakhir: " + educationLevel);
        System.out.println("Pengalaman Kerja   : " + yearsOfExperience + " Tahun");
        System.out.println("Dokumen Lengkap    : "
                + (hasCompletedDocuments ? "Lengkap (TRUE)" : "Tidak Lengkap (FALSE)"));
        System.out.println(sep);
        System.out.printf("Skor Tes Logika    : %.2f (Bobot 40%%)%n", logicScore);
        System.out.printf("Skor Tes Coding    : %.2f (Bobot 60%%)%n", codingScore);
        System.out.printf("SKOR RATA-RATA     : %.2f%n", finalScore);
        System.out.println("GRADE PENCAPAIAN   : " + grade);
        System.out.println(sep);
        System.out.println("HASIL KELAYAKAN    : " + eligibility);
        System.out.println("STATUS PENGUJIAN   : " + testStatus);
        System.out.println(line);

        scanner.close();
    }
}