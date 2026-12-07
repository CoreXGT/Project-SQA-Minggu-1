package com.juaracoding;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexResi {
    private static final Pattern TRX_PATTERN = Pattern.compile(
            "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*"
                    + "Kirim:\\s*(\\d{4}-\\d{2}-\\d{2}\\s\\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*"
                    + "Pengirim:\\s*(\\d+)\\s*\\(([^)]+)\\)\\s*\\|\\s*"
                    + "Penerima:\\s*([A-Z]+)-(\\d+)\\s*\\(([^)]+)\\)\\s*\\|\\s*"
                    + "Berat:\\s*(Rp\\s*[\\d.]+,\\d{2})\\s*\\|\\s*"
                    + "Layanan:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*"
                    + "Tarif/KG:"
                    + "Status:\\s*(\\w+)");

    public static void main(String[] args) {
        String[] rawShipments = {
                "RESI: JNE-20261201-A7K2M9 | Kirim: 2026-12-01 09:10:15 | Pengirim: Dewi Lestari (Jakarta) | Penerima: Agus Prasetyo (Surabaya) | Berat: 2,5 kg | Layanan: REGULER | Tarif/kg: Rp 12.000,00 | Status: DIKIRIM",
                "RESI: JNT-20261203-B3X8Q1 | Kirim: 2026-12-03 13:45:00 | Pengirim: Rudi Hartono (Bandung) | Penerima: Maya Sari (Medan) | Berat: 0,8 kg | Layanan: REGULER | Tarif/kg: Rp 18.500,00 | Status: DIKIRIM",
                "RESI: SCP-20261204-C9D4E7 | Kirim: 2026-12-04 15:20:30 | Pengirim: Toko Buku Ilmu (Yogyakarta) | Penerima: Hendra Gunawan (Semarang) | Berat: 10,2 kg | Layanan: SAME_DAY | Tarif/kg: Rp 25.000,00 | Status: DIKIRIM",
                "RESI: ANT-20261204-F1G5H2 | Kirim: 2026-12-04 10:05:00 | Pengirim: Lina Marlina (Bekasi) | Penerima: Tono Wijaya (Jakarta) | Berat: 1,0 kg | Layanan: SAME_DAY | Tarif/kg: Rp 22.000,00 | Status: DIKIRIM",
                "RESI: JNE-20261130-K8L2M4 | Kirim: 2026-12-02 08:30:00 | Pengirim: PT Maju Jaya (Tangerang) | Penerima: Sari Dewi (Bandung) | Berat: 3,1 kg | Layanan: EXPRESS | Tarif/kg: Rp 15.000,00 | Status: DIKIRIM",
                "RESI: XYZ-2026-12-05-123 | Kirim: 2026-12-05 11:00:00 | Pengirim: Anonim (Depok) | Penerima: Budi (Bogor) | Berat: 1,2 kg | Layanan: REGULER | Tarif/kg: Rp 10.000,00 | Status: DIKIRIM"
        };
    }

}
