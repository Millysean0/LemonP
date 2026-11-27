package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;

/**
 * Chapter 1: Januari 2053 — 'Prosedur Standar'
 * Introduces the baseline mechanics, moral baseline, and Alice's initial cheerfulness.
 */
public class Chapter1January extends Chapter {
    public Chapter1January() {
        super(
            1,
            "Januari 2053",
            "Prosedur Standar",
            "Darurat nasional baru ditetapkan pasca-mutasi spora 'Project Canopy'. Benteng Sektor 04\n" +
            "masih beroperasi secara teratur di bawah protokol triase Kementerian Kesehatan dan Vespera-Biotech.\n" +
            "Gaji bulanan pertama (1.200 CR) telah disalurkan.",
            "Ingat protokolnya, Mercer. Di atas 45% lignifikasi otak, jaringan saraf tidak bisa dipulihkan.\n" +
            "Jangan dengarkan tangisan mereka. Itu bukan manusia yang bicara—itu parasit yang meniru suara\n" +
            "manusia agar kau membuka pintu.",
            3,
            "Kak Julian! Uangnya sudah masuk! Tadi aku langsung lari ke kios Pak Hendra beli 2 filter\n" +
            "udara baru sama 10 kaleng persik kesukaan kita. Sekolah diliburkan lagi karena kabut kuning di luar\n" +
            "makin tebal, tapi kamarku sekarang bersih banget udaranya!\n\n" +
            "Oh iya, aku gambar burung gereja di jendela kamar biar nggak sepi. Kakak jangan lupa tidur ya\n" +
            "di dalam benteng. Alice sayang Kakak."
        );

        // Subject #0104 - Arthur Pendelton (Terminal case)
        addPatient(new InfectedPatient(
            "Arthur Pendelton",
            "#0104",
            62,
            "Pekerja Sanitasi Distrik",
            40.4,
            142,
            82,
            "Bilik 01",
            "Nak... tolong jangan nyalakan api itu. Aku bisa merasakan ranting-ranting tumbuh di dalam tulang rusukku, sakit sekali... tapi aku masih ingat nama cucuku. Namanya Clara! Tolong, beri aku satu suntikan saja, aku janji akan bekerja membersihkan selokan tanpa dibayar seumur hidupku...",
            "Tukang bersih saluran kota selama 30 tahun. Terpapar spora saat membersihkan filter air limbah yang mampet oleh serat kayu.",
            "Paparan Spora Saluran Limbah Kota"
        ));

        // Subject #0105 - Nadia Lindqvist (Salvageable case)
        addPatient(new InfectedPatient(
            "Nadia Lindqvist",
            "#0105",
            24,
            "Perawat Relawan Distrik",
            37.8,
            88,
            18,
            "Bilik 02",
            "Petugas... masker saya robek saat mengurus posko darurat di distrik kumuh. Saya masih ingin hidup... tolong periksa paru-paru saya, saya masih bisa mengabdi merawat mereka yang terluka...",
            "Perawat sukarela di klinik darurat Distrik Luar. Terpapar ketika merawat pasien yang batuk darah kayu.",
            "Insiden Masker Robek di Posko Medis"
        ));

        addComms("[MEMO KLASIFIKASI #01] Kemenkes: Pasien dengan lignifikasi di bawah 45% berhak atas 1 dosis Xylo-Serum.");
        addComms("[LOG GARNISUN SEKTOR 04] Pagar luar sisi timur dalam status aman. Tidak ada penerobosan Hollow.");
    }

    @Override
    public void onChapterStart(GameState state) {
        state.getPlayer().addCredits(1200);
    }

    @Override
    public boolean checkChapterCompletion(GameState state) {
        for (Patient p : getPatients()) {
            if (!p.isProcessed()) {
                return false;
            }
        }
        return isAliceMessageRead();
    }

    @Override
    public void onChapterComplete(GameState state) {
        setCompleted(true);
    }
}
