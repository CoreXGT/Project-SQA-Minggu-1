package com.juaracoding.tugas;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * E-Commerce Cart & Discount Matrix Validator (Java 21)
 */
public class CartMatrixValidator {

    // Aturan diskon voucher
    static final long BATAS_DISKON_10 = 10_000_000L;
    static final long BATAS_DISKON_5 = 5_000_000L;
    static final long MAKS_DISKON_10 = 1_500_000L;

    public static void main(String[] args) {

        // ===== 1. Dataset Item Belanja =====
        String[] namaBarang = { "Laptop Asus SDET", "Mechanical Keyboard", "Mouse Wireless",
                "USB-C Hub", "Monitor 24 Inch" };
        long[] hargaSatuan = { 14500000, 850000, 250000, 350000, 2100000 };
        int[] kuantitas = { 1, 2, 2, 1, 1 };
        boolean[] stokTersedia = { true, true, true, false, true };

        long totalBelanja = 0;
        int jumlahItemDibeli = 0;
        int indexTermahal = -1;

        String garis = "=".repeat(78);
        String garisTipis = "-".repeat(78);

        System.out.println(garis);
        System.out.println("            STRUK PENGUJIAN - CART & DISCOUNT MATRIX VALIDATOR");
        System.out.println(garis);
        System.out.printf("%-3s %-22s %15s %5s %18s %10s%n",
                "No", "Nama Barang", "Harga Satuan", "Qty", "Subtotal", "Status");
        System.out.println(garisTipis);

        // ===== 2. Perulangan for untuk menghitung subtotal =====
        for (int i = 0; i < namaBarang.length; i++) {

            // Barang stok habis -> dilewati dengan continue
            if (!stokTersedia[i]) {
                System.out.printf("%-3d %-22s %15s %5d %18s %10s%n",
                        (i + 1), namaBarang[i], rupiah(hargaSatuan[i]),
                        kuantitas[i], "-", "SKIP");
                System.out.println("    Warning: " + namaBarang[i] + " Stok Kosong!");
                continue;
            }

            long subtotal = hargaSatuan[i] * kuantitas[i];
            totalBelanja += subtotal;
            jumlahItemDibeli++;

            // Cari barang paling mahal (berdasarkan harga satuan) yang berhasil dibeli
            if (indexTermahal == -1 || hargaSatuan[i] > hargaSatuan[indexTermahal]) {
                indexTermahal = i;
            }

            System.out.printf("%-3d %-22s %15s %5d %18s %10s%n",
                    (i + 1), namaBarang[i], rupiah(hargaSatuan[i]),
                    kuantitas[i], rupiah(subtotal), "OK");
        }

        System.out.println(garisTipis);

        // ===== 3. Diskon Voucher =====
        long diskon;
        String keteranganDiskon;

        if (totalBelanja >= BATAS_DISKON_10) {
            diskon = totalBelanja * 10 / 100; // Rp1.880.000
            // System.out.println("diskon " + diskon);
            if (diskon > MAKS_DISKON_10) {
                diskon = MAKS_DISKON_10;
                keteranganDiskon = "10%, dibatasi maks. " + rupiah(MAKS_DISKON_10);
            } else {
                keteranganDiskon = "10%";
            }
        } else if (totalBelanja >= BATAS_DISKON_5) {
            diskon = totalBelanja * 5 / 100;
            keteranganDiskon = "5%";
        } else {
            diskon = 0;
            keteranganDiskon = "Tidak ada diskon";
        }

        long totalBayar = totalBelanja - diskon;

        // ===== 4. Ringkasan Struk =====
        System.out.printf("%-35s : %d dari %d item%n",
                "Jumlah Item Berhasil Dibeli", jumlahItemDibeli, namaBarang.length);

        if (indexTermahal != -1) {
            System.out.printf("%-35s : %s (%s)%n", "Barang Paling Mahal",
                    namaBarang[indexTermahal], rupiah(hargaSatuan[indexTermahal]));
        } else {
            System.out.printf("%-35s : %s%n", "Barang Paling Mahal", "-");
        }

        System.out.println(garisTipis);
        System.out.printf("%-35s : %20s%n", "Total Belanja Bersih", rupiah(totalBelanja));
        System.out.printf("%-35s : %20s%n", "Diskon Voucher", "- " + rupiah(diskon));
        System.out.printf("%-35s   %s%n", "", "(" + keteranganDiskon + ")");
        System.out.println(garisTipis);
        System.out.printf("%-35s : %20s%n", "TOTAL BAYAR", rupiah(totalBayar));
        System.out.println(garis);

        // ===== 5. Hasil Validasi Uji =====
        long expectedTotal = 14_500_000L + 1_700_000L + 500_000L + 2_100_000L; // 18.800.000
        long expectedBayar = expectedTotal - MAKS_DISKON_10; // 17.300.000

        System.out.println("HASIL VALIDASI UJI:");
        validasi("Total belanja bersih", expectedTotal, totalBelanja);
        validasi("Diskon voucher", MAKS_DISKON_10, diskon);
        validasi("Total bayar", expectedBayar, totalBayar);
        System.out.println(garis);
    }

    // Format rupiah: Rp14.500.000
    static String rupiah(long nilai) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        nf.setMaximumFractionDigits(0);
        return nf.format(nilai);
    }

    static void validasi(String label, long expected, long actual) {
        String status = (expected == actual) ? "PASSED" : "FAILED";
        System.out.printf("  [%s] %-22s expected=%s | actual=%s%n",
                status, label, rupiah(expected), rupiah(actual));
    }
}