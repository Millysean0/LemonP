package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;
import utils.PatientGenerator;
import java.util.Random;

/**
 * Chapter 1: Januari 2053  -  'Prosedur Standar'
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
            "Jangan dengarkan tangisan mereka. Itu bukan manusia yang bicara - itu parasit yang meniru suara\n" +
            "manusia agar kau membuka pintu.",
            3,
            "Kak Julian! Uangnya sudah masuk! Tadi pagi aku langsung lari ke kios Pak Hendra membeli 2 filter\n" +
            "udara baru dan 10 kaleng buah persik kesukaan kita berdua! Waktu kupasang filternya, bunyi dengungnya\n" +
            "seperti lagu pengantar tidur - untuk pertama kalinya dalam sebulan, aku bisa menghirup udara tanpa terbatuk.\n\n" +
            "Sekolah diliburkan lagi karena kabut kuning di luar makin pekat, jadi aku menggambar dua burung gereja\n" +
            "di kaca jendela supaya kamar ini tidak terasa terlalu sunyi. Satu burung kecil, satu lagi lebih besar - itu Kakak.\n" +
            "Kakak jangan lupa makan dan tidur ya di dalam benteng. Jangan terlalu memaksakan diri.\n" +
            "Alice sayang Kakak selamanya."
        );

        // Subject #0104 - Arthur Pendelton (Terminal case)
        InfectedPatient arthur = new InfectedPatient(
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
        );
        arthur.setDialogueBranches(
            "Saluran air bawah blok selatan tersumbat akar kuning. Masker kainku sobek terkena besi berkarat, dan dalam dua jam dadaku sudah terasa panas.",
            "Clara baru berulang tahun ke-16 bulan lalu... Aku cuma ingin pulang membawakannya roti hangat. Apa aku masih terlihat seperti manusia, Nak?",
            "Jangan bohongi aku! Aku tahu angkaku tinggi... 82%, kan? Aku bisa dengar suara ranting berderit di dalam telingaku sendiri... tolong akhiri saja kalau memang tak ada harapan..."
        );
        addPatient(arthur);

        // Subject #0105 - Nadia Lindqvist (Salvageable case)
        InfectedPatient nadia = new InfectedPatient(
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
        );
        nadia.setDialogueBranches(
            "Seorang pasien di posko batuk keras tepat saat tali masker N95 saya putus. Saya langsung mencuci wajah dan melapor ke gerbang Sektor 04.",
            "Terima kasih sudah bicara dengan saya, Petugas. Di sebelah saya pria tua itu terus memanggil nama cucunya... hati saya hancur mendengarnya.",
            "Silakan periksa rekam medis dan pupil saya! Saya tidak menyembunyikan luka apa pun. Lignifikasi saya baru 18%, saya masih bisa diselamatkan!"
        );
        addPatient(nadia);

        // Randomized procedural patient per run (keeps each run unique!)
        addPatient(PatientGenerator.createRandomPatient("#0106", "Bilik 03", new Random().nextBoolean()));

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
