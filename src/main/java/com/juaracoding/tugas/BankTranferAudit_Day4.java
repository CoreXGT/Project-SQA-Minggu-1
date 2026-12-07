package com.juaracoding.tugas;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BankTranferAudit_Day4 {
    public static void main(String[] args) {
        String[] rawTransfers = {
                "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",
                "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        Pattern pattern = Pattern.compile(
                "TRX:\\s*(?<kode>FT\\d{8}-\\d{6})\\s*\\|\\s*" +
                        "Waktu:\\s*(?<waktu>\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*" +
                        "Rek Asal:[^|]+\\|\\s*" +
                        "Rek Tujuan:\\s*(?<bank>[A-Z]+)-(?<rekening>\\d+)\\s*\\((?<nama>[^)]+)\\)\\s*\\|\\s*" +
                        "Nominal:\\s*(?<nominal>Rp\\s*[\\d.]+,\\d{2})\\s*\\|\\s*" +
                        "Tipe:\\s*(?<tipe>BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*" +
                        "Status:\\s*(?<status>[A-Z]+)");

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        // Jam operasional RTGS
        final LocalTime RTGS_OPEN = LocalTime.of(8, 0, 0);
        final LocalTime RTGS_CUTOFF = LocalTime.of(15, 0, 0);

        for (String raw : rawTransfers) {
            Matcher m = pattern.matcher(raw);
            if (m.find()) {
                String kode = m.group("kode");
                LocalDateTime waktu = LocalDateTime.parse(m.group("waktu"), fmt);
                String bank = m.group("bank");
                String rekening = m.group("rekening");
                String nama = m.group("nama");
                String tipe = m.group("tipe");
                String status = m.group("status");

                // 1. Bersihkan teks nominal: hapus "Rp", titik, spasi; koma desimal jadi titik
                String nominalBersih = m.group("nominal")
                        .replace("Rp", "")
                        .replace(".", "")
                        .replace(" ", "")
                        .replace(",", ".");
                double nominal = Double.parseDouble(nominalBersih);// 8000000

                // 2. Biaya admin berdasarkan tipe transfer
                double biayaAdmin;
                switch (tipe) {
                    case "BI-FAST":
                        biayaAdmin = 2500.00;
                        break;
                    case "REALTIME_ONLINE":
                        biayaAdmin = 6500.00;
                        break;
                    case "RTGS":
                        biayaAdmin = 30000.00;
                        break;
                    default:
                        biayaAdmin = 0.00;
                }

                // 3. Total debit
                double totalDebit = nominal + biayaAdmin;

                // Validasi cut-off khusus RTGS
                String statusKliring = null;
                if (tipe.equals("RTGS")) {
                    LocalTime jam = waktu.toLocalTime();
                    if (jam.isAfter(RTGS_CUTOFF)) {
                        statusKliring = "[PENDING_NEXT_DAY_SETTLEMENT]";
                        // System.out.println(status);
                        // if (status.equals("SUCCES")) {
                        // System.out.println("Status tidak sesuai");
                        // }

                    } else {
                        statusKliring = "[SAME_DAY_SETTLED]";
                    }
                }

                System.out.println("Kode        : " + kode);
                System.out.println("Waktu       : " + fmt.format(waktu));
                // System.out.println("Waktu : " + waktu);

                System.out.println("Tujuan      : " + nama + " (" + bank + "-" + rekening + ")");
                System.out.println("Tipe        : " + tipe);
                System.out.println("Nominal     : " + rupiah.format(nominal));
                System.out.println("Biaya Admin : " + rupiah.format(biayaAdmin));
                System.out.println("Total Debit : " + rupiah.format(totalDebit));

                // System.out.println("Nominal : " + nominal);
                // System.out.println("Biaya Admin : " + biayaAdmin);
                // System.out.println("Total Debit : " + totalDebit);

                if (statusKliring != null) {
                    System.out.println("Status Kliring : " + statusKliring);
                    if (status.equals("SUCCESS")) {
                        System.out.println("STATUS TIDAK SESUAI <----------------------------------------");
                    }
                }

                // System.out.println();
                // System.out.println("=== REKAPITULASI ===");
                // System.out.printf("Total Transfer Bersih : Rp %s%n", rupiah.format(nominal));
                // System.out.printf("Total Biaya Admin Perbankan : Rp %s%n",
                // rupiah.format(biayaAdmin));
                // System.out.printf("Total Pengurangan Saldo (Grand Debit) : Rp %s%n",
                // rupiah.format(totalDebit));
                System.out.println("----------------------------------------");
            }
        }
    }
}