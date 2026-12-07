package com.juaracoding.tugas;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BankTransferAudit {

    // Biaya admin per tipe transfer
    private static final double FEE_BI_FAST = 2_500.00;
    private static final double FEE_REALTIME_ONLINE = 6_500.00;
    private static final double FEE_RTGS = 30_000.00;

    // Jam operasional RTGS: 08:00:00 s/d 15:00:00
    private static final LocalTime RTGS_CUTOFF = LocalTime.of(15, 0, 0);

    private static final DateTimeFormatter TS_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Group: 1=Kode TRX, 2=Timestamp, 3=Rek Asal, 4=Nama Asal,
    // 5=Bank Tujuan, 6=No Rek Tujuan, 7=Nama Tujuan,
    // 8=Nominal (mentah), 9=Tipe, 10=Status
    private static final Pattern TRX_PATTERN = Pattern.compile(
            "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*"
                    + "Waktu:\\s*(\\d{4}-\\d{2}-\\d{2}\\s\\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*"
                    + "Rek Asal:\\s*(\\d+)\\s*\\(([^)]+)\\)\\s*\\|\\s*"
                    + "Rek Tujuan:\\s*([A-Z]+)-(\\d+)\\s*\\(([^)]+)\\)\\s*\\|\\s*"
                    + "Nominal:\\s*(Rp\\s*[\\d.]+,\\d{2})\\s*\\|\\s*"
                    + "Tipe:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*"
                    + "Status:\\s*(\\w+)");

    /**
     * Hapus "Rp", titik ribuan, dan spasi; koma desimal diubah jadi titik, lalu
     * parse ke double.
     */
    static double parseNominal(String raw) {
        String clean = raw.replace("Rp", "")
                .replace(".", "")
                .replace(" ", "")
                .replace(",", ".");
        return Double.parseDouble(clean);
    }

    static double adminFee(String tipe) {
        switch (tipe) {
            case "BI-FAST":
                return FEE_BI_FAST;
            case "REALTIME_ONLINE":
                return FEE_REALTIME_ONLINE;
            case "RTGS":
                return FEE_RTGS;
            default:
                throw new IllegalArgumentException("Tipe transfer tidak dikenal: " + tipe);
        }
    }

    /** Status kliring hanya relevan untuk RTGS; tipe lain ditandai "-". */
    static String clearingStatus(String tipe, LocalDateTime waktu) {
        if (!"RTGS".equals(tipe)) {
            return "-";
        }
        LocalTime jam = waktu.toLocalTime();
        return jam.isAfter(RTGS_CUTOFF) ? "[PENDING_NEXT_DAY_SETTLEMENT]" : "[SAME_DAY_SETTLED]";
    }

    public static void main(String[] args) {
        String[] rawTransfers = {
                "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",
                "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        NumberFormat rupiah = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        rupiah.setMinimumFractionDigits(2);
        rupiah.setMaximumFractionDigits(2);

        double totalNominal = 0;
        double totalFee = 0;
        double grandTotalDebit = 0;

        String line = "+" + "-".repeat(21) + "+" + "-".repeat(21) + "+" + "-".repeat(38)
                + "+" + "-".repeat(19) + "+" + "-".repeat(17) + "+" + "-".repeat(13)
                + "+" + "-".repeat(19) + "+" + "-".repeat(32) + "+";
        String rowFmt = "| %-19s | %-19s | %-36s | %17s | %-15s | %11s | %17s | %-30s |%n";

        System.out.println("=== AUDIT MUTASI TRANSFER PERBANKAN ===");
        System.out.println(line);
        System.out.printf(rowFmt, "Kode TRX", "Waktu", "Tujuan", "Nominal (Rp)", "Tipe",
                "Admin (Rp)", "Total Debit (Rp)", "Status Kliring");
        System.out.println(line);

        for (String raw : rawTransfers) {
            Matcher m = TRX_PATTERN.matcher(raw);
            if (!m.find()) {
                System.out.println("[WARN] Format log tidak valid, dilewati: " + raw);
                continue;
            }

            String kode = m.group(1);
            LocalDateTime waktu = LocalDateTime.parse(m.group(2), TS_FORMAT);
            String bank = m.group(5);
            String noRek = m.group(6);
            String namaTujuan = m.group(7);
            double nominal = parseNominal(m.group(8));
            String tipe = m.group(9);

            double fee = adminFee(tipe);
            double totalDebit = nominal + fee;
            String kliring = clearingStatus(tipe, waktu);

            totalNominal += nominal;
            totalFee += fee;
            grandTotalDebit += totalDebit;

            String tujuan = namaTujuan + " (" + bank + "-" + noRek + ")";
            System.out.printf(rowFmt, kode, waktu.format(TS_FORMAT), tujuan,
                    rupiah.format(nominal), tipe, rupiah.format(fee),
                    rupiah.format(totalDebit), kliring);
        }
        System.out.println(line);

        System.out.println();
        System.out.println("=== REKAPITULASI ===");
        System.out.printf("Total Transfer Bersih                 : Rp %s%n", rupiah.format(totalNominal));
        System.out.printf("Total Biaya Admin Perbankan           : Rp %s%n", rupiah.format(totalFee));
        System.out.printf("Total Pengurangan Saldo (Grand Debit) : Rp %s%n", rupiah.format(grandTotalDebit));
    }
}
