package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;

/**
 * Chapter 3: Maret 2053 — 'Retakan di Dinding'
 * Horror escalates: The East Wing breaches, Thomas is killed, Alice shows early infection signs.
 */
public class Chapter3March extends Chapter {
    private boolean radioPlayed;

    public Chapter3March() {
        super(
            3,
            "Maret 2053",
            "Retakan di Dinding",
            "Distrik pinggiran mulai runtuh total. Kabut kuning menebal hingga jarak pandang 5 meter.\n" +
            "Garnisun militer melaporkan gelombang migrasi The Hollow yang semakin agresif.",
            "Waspada terhadap data palsu. Banyak subjek menyuntikkan anestesi untuk menipu sensor detak jantung.\n" +
            "Jika ada keraguan sedikit pun, aktifkan LEMON.",
            2,
            "kakk, maaf ya baru ngetik. jari tanganku kaku bbrapa minggu ini, susah bgt buat pencet layar hp.\n" +
            "mungkin krn musim hujan dingin bgt di luar sini jadi rematik ringan hehe.\n\n" +
            "tadi malam ada suara tembakan dari arah tembok benteng kakak. kakak baik2 aja kan di dalam?\n" +
            "jangan lupa makan ya. alice kangen suara kakak."
        );
        this.radioPlayed = false;

        // Subject #0301 - Letnan Meyer
        addPatient(new InfectedPatient(
            "Letnan Meyer",
            "#0301",
            38,
            "Prajurit Pengawal Tembok Luar",
            39.1,
            110,
            42,
            "Bilik 01",
            "Petugas Mercer! Saya terluka saat menahan gerbangSayap Timur agar warga sipil bisa lari! Lignifikasi saya 42%—masih di bawah batas! Berikan saya serum itu, garnisun kekurangan senapan di dinding!",
            "Prajurit veteran benteng. Terkena serpihan tulang kayu saat ledakan granat di parit luar.",
            "Pertempuran Parit Sayap Timur"
        ));

        // Subject #0302 - Clara Pendelton (Arthur's granddaughter!)
        addPatient(new InfectedPatient(
            "Clara Pendelton",
            "#0302",
            16,
            "Pelajar Distrik Luar",
            38.4,
            96,
            29,
            "Bilik 02",
            "Tolong... saya mencari kakek saya, Arthur... Kakek bilang dia dipanggil ke posko triase bulan Januari lalu tapi belum pulang sampai sekarang... Dada saya mulai terasa sesak, tolong sembuhkan saya...",
            "Cucu dari mendiang Arthur Pendelton (#0104). Terinfeksi saat mencari kakeknya di zona karantina.",
            "Pencarian Keluarga di Zona Karantina"
        ));

        addComms("[REKAMAN AUDIO DARURAT // POS SAYAP TIMUR]:\n" +
                 "THOMAS: 'Julian! Sialan, dia berbohong! Pasien bangsawan itu menyembunyikan gigitan di ketiaknya!\n" +
                 "Dia baru saja berubah di ruang pemulihan! Kulitnya keras seperti baja, peluru kami memantul dari dadanya!'\n" +
                 "KOMANDAN VANE: 'Semua unit, tutup pintu sekat baja Sayap Timur sekarang! Segel beton cair!'\n" +
                 "THOMAS: 'Vane! Aku masih di dalam! Pintunya menutup! Julian, tolong buka kunci manual—TIDAK, LEPAS! TANGANNYA SEPERTI KAYU BESI—'\n" +
                 "[SINYAL TERPUTUS // SUARA TULANG BERDERIT PATAH]");
    }

    @Override
    public void onChapterStart(GameState state) {
        state.getPlayer().addCredits(1200);
        // Tragedi Sayap Timur causes psychological shock
        state.getPlayer().modifySanity(-10);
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
