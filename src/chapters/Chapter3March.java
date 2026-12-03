package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;

/**
 * Chapter 3: Maret 2053  -  'Retakan di Dinding'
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
            "kakk... maaf ya kalau tulisanku berantakan. jari-jariku kaku dan dingin bgt dua minggu ini, susah buat nekan tombol layar.\n" +
            "mungkin krn hujan abu di luar bikin sendi kaku aja hehe. jangan ketawain tulisan adikmu ya.\n\n" +
            "tadi malam ada suara sirine panjang dan tembakan beruntun dari arah tembok timur benteng kakak.\n" +
            "aku peluk buku gambar burung kita semalaman di bawah meja sambil nutup telinga.\n" +
            "kakak baik-baik aja kan di dalam sana? tolong jangan tinggalin aku sendirian ya kak...\n" +
            "di dunia yang mulai membatu ini, alice cuma punya kakak."
        );
        this.radioPlayed = false;

        // Subject #0301 - Letnan Meyer
        InfectedPatient meyer = new InfectedPatient(
            "Letnan Meyer",
            "#0301",
            38,
            "Prajurit Pengawal Tembok Luar",
            39.1,
            110,
            42,
            "Bilik 01",
            "Petugas Mercer! Saya terluka saat menahan gerbang Sayap Timur agar warga sipil bisa lari! Lignifikasi saya 42% - masih di bawah batas! Berikan saya serum itu, garnisun kekurangan senapan di dinding!",
            "Prajurit veteran benteng. Terkena serpihan tulang kayu saat ledakan granat di parit luar.",
            "Pertempuran Parit Sayap Timur"
        );
        meyer.setDialogueBranches(
            "Saya memimpin regu 4 menutup celah pagar timur. Salah satu Hollow meledak tepat di depan tameng baja kami - serpihan kayunya menancap di bahu saya.",
            "Dengar, Mercer... saya tahu Anda melihat rekan kita Thomas gugur di radio tadi. Jika saya tumbang juga, siapa yang menjaga pintu luar untuk adik Anda?",
            "42%! Angkanya tepat di bawah batas 45%! Jangan ragu-ragu seperti birokrat - suntikkan serum itu sebelum akarnya naik ke leher saya!"
        );
        addPatient(meyer);

        // Subject #0302 - Clara Pendelton (Arthur's granddaughter!)
        InfectedPatient clara = new InfectedPatient(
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
        );
        clara.setDialogueBranches(
            "Saya menyusup ke dekat posko limbah tempat Kakek Arthur bekerja bulan Januari lalu. Saya cuma ingin mencari syal Kakek yang tertinggal...",
            "Petugas... wajah Anda pucat sekali waktu mendengar nama Kakek Arthur. Apakah Kakek baik-baik saja di dalam Distrik Dalam? Tolong katakan dia masih hidup...",
            "Saya tidak takut jarum suntik, Pak! Lignifikasi saya baru 29%. Tolong sembuhkan saya supaya saya bisa terus mencari Kakek..."
        );
        addPatient(clara);

        // Subject #0303 - Dr. Jonas Hale (Deceptive case: injected anesthetic!)
        InfectedPatient jonas = new InfectedPatient(
            "Dr. Jonas Hale",
            "#0303",
            41,
            "Asisten Peneliti Lab Sektor 04",
            39.6,
            72, // Artificially low HR due to anesthetic!
            54,
            "Bilik 03",
            "Mercer, kawan lama! Jangan buang waktumu menatap monitor. Detak jantungku tenang - 72 bpm! Aku cuma kelelahan kerja lembur di lab...",
            "Rekan sesama peneliti yang tertangkap kamera membawa ampul anestesi penekan detak jantung sebelum masuk bilik.",
            "Paparan Spora Lab + Penyalahgunaan Anestesi"
        );
        jonas.setDialogueBranches(
            "Aku hanya terpeleset di lorong bawah tanah! Tidak ada spora yang masuk ke paru-paruku, sungguh!",
            "Julian, kita sama-sama ilmuwan... kau tahu aku punya dua anak di Citadel. Tolong tutup mata soal angka lignifikasi itu sekali ini saja...",
            "Sialan... kau melihat bekas suntikan di pergelangan tanganku ya?! Aku cuma menyuntikkan lidokain supaya sensor jantung tidak berbunyi... Aku tidak mau dibakar!"
        );
        addPatient(jonas);

        addComms("[REKAMAN AUDIO DARURAT // POS SAYAP TIMUR]:\n" +
                 "THOMAS: 'Julian! Sialan, dia berbohong! Pasien bangsawan itu menyembunyikan gigitan di ketiaknya!\n" +
                 "Dia baru saja berubah di ruang pemulihan! Kulitnya keras seperti baja, peluru kami memantul dari dadanya!'\n" +
                 "KOMANDAN VANE: 'Semua unit, tutup pintu sekat baja Sayap Timur sekarang! Segel beton cair!'\n" +
                 "THOMAS: 'Vane! Aku masih di dalam! Pintunya menutup! Julian, tolong buka kunci manual - TIDAK, LEPAS! TANGANNYA SEPERTI KAYU BESI - '\n" +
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
