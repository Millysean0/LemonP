package utils;

import characters.InfectedPatient;
import java.util.Random;

/**
 * Generates randomized procedural patients per run so each playthrough feels fresh,
 * while story-critical characters remain fixed.
 */
public class PatientGenerator {
    private static final Random RNG = new Random();

    private static final String[] FIRST_NAMES = {
        "Bram", "Soren", "Klara", "Darius", "Hana", "Milo", "Tessa", "Nolan", "Rina", "Victor"
    };
    private static final String[] LAST_NAMES = {
        "Kovac", "lind", "Voss", "halvorsen", "Sato", "Mercy", "Kessler", "Alvarez", "Orlov", "Bauer"
    };
    private static final String[] ROLES = {
        "Teknisi Pipa", "Petugas Logistik", "Kurir Distrik", "Penjaga Gerbang", "Perawat Klinik", "Pekerja Generator"
    };
    private static final String[] HISTORIES = {
        "Terpapar kabut spora saat memperbaiki segel pintu sektor luar.",
        "Mengaku hanya melewati lorong ventilasi yang bocor selama lima menit.",
        "Ditemukan patroli garnisun di dekat pagar karantina dengan luka gores di lengan.",
        "Relawan distribusi makanan yang kehabisan filter masker di tengah shift."
    };

    public static InfectedPatient createRandomPatient(String subjectId, String chamber, boolean forceSalvageable) {
        String name = FIRST_NAMES[RNG.nextInt(FIRST_NAMES.length)] + " "
            + capitalize(LAST_NAMES[RNG.nextInt(LAST_NAMES.length)]);
        int age = 19 + RNG.nextInt(42);
        String role = ROLES[RNG.nextInt(ROLES.length)];

        int lig = forceSalvageable ? (14 + RNG.nextInt(26)) : (52 + RNG.nextInt(36));
        double temp = lig > 45 ? (39.0 + RNG.nextInt(15) / 10.0) : (37.3 + RNG.nextInt(11) / 10.0);
        int hr = lig > 45 ? (118 + RNG.nextInt(28)) : (76 + RNG.nextInt(24));

        String dialog = lig > 45
            ? "Tolong... dadaku panas sekali seperti terbakar kayu, tapi aku masih ingat namaku! Jangan nyalakan insinerator itu!"
            : "Petugas, saya langsung melapor begitu masker saya sobek. Tolong periksa angkanya, saya masih bisa diselamatkan!";

        String history = HISTORIES[RNG.nextInt(HISTORIES.length)];
        InfectedPatient p = new InfectedPatient(
            name, subjectId, age, role, temp, hr, lig, chamber, dialog, history,
            lig > 45 ? "Paparan Spora Berat" : "Paparan Spora Ringan"
        );

        p.setDialogueBranches(
            "Angin kuning menerobos pos kami tiba-tiba. Saya sempat menutup mulut dengan lengan baju, tapi tetap terhirup.",
            lig > 45 ? "Tolong... kalau memang sudah terlambat, sampaikan ke keluargaku di blok barat bahwa aku tidak menyerah..." : "Terima kasih sudah mendengarkan, Petugas. Saya cuma ingin pulang hidup-hidup.",
            lig > 45 ? "Saya nggak pakai anestesi! Oke, memang napas saya bunyi kayu... tapi kasih saya satu kesempatan saja!" : "Silakan cek semua sensor! Tidak ada yang saya sembunyikan!"
        );

        // 35% chance for a high-infection patient to arrive with forged pre-filled safe documents!
        if (!forceSalvageable && RNG.nextInt(100) < 35) {
            int fakeLig = 18 + RNG.nextInt(18);
            p.configureFakeRecords(fakeLig, 37.2, 76);
            p.setDialogueBranches(
                "Berkas saya sudah diisi petugas pos depan kok! Anda nggak perlu buang waktu nanya lagi.",
                "Saya baik-baik saja, sungguh... tangan saya cuma sedikit kedinginan. Suntik aja obatnya sekarang.",
                "Sial! Oke, kartu pemeriksaan itu memang saya beli dari calo pos depan! Aslinya infeksi saya sudah " + lig + "%!"
            );
        }
        return p;
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
