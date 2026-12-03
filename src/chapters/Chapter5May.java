package chapters;

import characters.InfectedPatient;
import characters.Patient;
import core.GameState;
import endings.Ending;
import endings.EndingType;
import utils.ConsoleFormatter;

/**
 * Chapter 5: Mei 2053  -  'Akar yang Membeku' (Klimaks Moral)
 * Final confrontation determining which of the 6 endings the player receives.
 */
public class Chapter5May extends Chapter {
    private Patient alicePatient;
    private Patient vancePatient;
    private Patient leoPatient;

    public Chapter5May() {
        super(
            5,
            "Mei 2053",
            "Akar yang Membeku",
            "Benteng Sektor 04 dikepung puluhan ribu kawanan Hollow. Sirene darurat meraung tanpa henti.\n" +
            "Protokol Karantina Akhir aktif. Hanya tersisa 1 DOSIS TERAKHIR Xylo-Serum murni di lemari pendingin.",
            "Mercer... seluruh kota di luar telah membatu. Benteng ini adalah benteng terakhir umat manusia.\n" +
            "Suntikkan serum itu kepada siapa pun yang bisa memastikan peradaban ini tidak padam selamanya.",
            1,
            ">> [TERMINAL OFFLINE  -  SINYAL TRANSMISI DIALIHKAN LANGSUNG KE BILIK ISOLASI 01]"
        );

        // Subject Alice Mercer
        alicePatient = new InfectedPatient(
            "Alice Mercer",
            "#0501",
            17,
            "Adik Kandung Julian / Pelajar",
            39.5,
            128,
            74, // Default first run: 74%
            "Bilik 01",
            "Kak Julian...? Aku tahu kakak ada di balik layar itu. Bau obat desinfektan di sini sama seperti baju kakak dulu... Maaf ya kak, buku gambar burungku jatuh di jalan. Mataku sekarang terasa berat dan keras sekali, aku nggak bisa lihat cahaya lampu lagi... tapi aku masih bisa dengar suara ketikan keyboard kakak...",
            "Adik kandung Julian Mercer. Mencapai gerbang barat benteng dengan serabut akar yang menjalar dari lengan ke rongga dada.",
            "Luka Cakaran Spora Saat Serbuan Apartemen C-14"
        );
        alicePatient.setDialogueBranches(
            "Waktu blok kita runtuh... aku terus berlari mengikuti lampu sorot menara benteng. Buku gambar burungku jatuh di lumpur, Kak... maaf ya...",
            "Kak Julian... tangan kakak di balik kaca masih hangat, ya? Jangan menangis, Kak... apa pun yang harus Kakak pilih malam ini, Alice tidak akan pernah menyalahkan Kakak.",
            "Jangan nyalakan api itu dulu, Kak... biarkan aku dengar suara Kakak satu menit lagi saja... aku takut sendirian di ruang gelap ini..."
        );
        addPatient(alicePatient);

        // Subject Dr. Aris Vance
        vancePatient = new InfectedPatient(
            "Dr. Aris Vance",
            "#0502",
            52,
            "Kepala Riset Biokimia Vespera-Biotech",
            37.6,
            82,
            14,
            "Bilik 02",
            "Julian! Aku berhasil! Formulanya lengkap di dalam koper baja ini! Aku baru tergores sepuluh menit lalu - hanya 14 persen! Berikan serum terakhir itu padaku! Kalau aku mati di sini, tidak ada satu pun ahli biokimia tersisa yang bisa membaca struktur enzim ini! Dunia akan membatu selamanya!",
            "Ilmuwan jenius pencipta formula serum. Membawa cetak biru Vaksin Penawar Massal Timber Heart.",
            "Tergores Pecahan Vial Spora di Koridor Laboratorium"
        );
        vancePatient.setDialogueBranches(
            "Satu vial spora mutan pecah saat aku melarikan diri dari lantai lab yang dijebol. Lignifikasiku masih 14% - satu dosis Xylo-Serum bisa menyelamatkanku sepenuhnya.",
            "Aku tahu... aku tahu siapa yang ada di Bilik 01, Julian. Aku sangat menyesal. Tapi jika aku mati hari ini, jutaan anak lain seperti Alice di seluruh dunia akan ikut membatu.",
            "Formula vaksin di koper ini menggunakan enkripsi biologis otakku! Tidak ada orang lain di benteng ini yang bisa menyintesisnya. Kau tahu secara medis apa arti angka 74%!"
        );
        addPatient(vancePatient);

        // Subject Leo Vane
        leoPatient = new InfectedPatient(
            "Leo Vane",
            "#0503",
            14,
            "Putra Komandan Garnisun",
            39.9,
            132,
            68,
            "Bilik 03",
            "Ayah... dada Leo sesak sekali... Ayah bilang benteng ini aman dari monster kayu...",
            "Putra tunggal Komandan Garrick Vane. Menderita asma kronis dan terinfeksi spora infiltrasi ventilasi.",
            "Infiltrasi Spora Saluran Ventilasi Garnisun"
        );
        leoPatient.setDialogueBranches(
            "Asap kuning masuk ke kamar komandan lewat lubang AC... Ayah tidak sempat membawaku ke ruang steril...",
            "Petugas... tolong bilang ke Ayah jangan ledakkan bomnya... Aku tidak mau semua orang di sini ikut mati karena aku...",
            "Ayah berteriak terus di radio... kepalaku sakit sekali mendengar suara ayah..."
        );
        addPatient(leoPatient);

        addComms("[SALURAN DARURAT GARNISUN MILITER // KOMANDAN GARRICK VANE]:\n" +
                 "'Dengar baik-baik, #04-K! Aku tahu adikmu ada di Bilik 01, dan ilmuwan gila itu ada di Bilik 02.\n" +
                 "Aku tidak peduli pada vaksin, dan aku tidak peduli pada dunia di luar tembok ini!\n" +
                 "Anakku satu-satunya ada di Bilik 03! Suntikkan serum terakhir itu ke Leo sekarang,\n" +
                 "atau aku ledakkan tangki oksigen utama dan kita semua mati tercekik dalam tiga menit!'");

        addComms("[SENSOR BIOMETRIK BILIK 01]: DNA Match 99.99%: ALICE MERCER. Status: KRITIS.");
    }

    @Override
    public void onChapterStart(GameState state) {
        state.getPlayer().addCredits(1200);

        // If NG+ and player warned Alice in Chapter 3, Alice's infection is only 28%!
        if (state.isNewGamePlus() && state.getPlayer().isWarnedEvac()) {
            alicePatient.setLignificationPercentage(28);
            alicePatient.setTemperature(37.5);
            alicePatient.setHeartRate(82);
            alicePatient.setDialogueAudio(
                "Kak Julian! Aku berhasil lari seperti yang kakak suruh! Lengan kiriku hanya tergores sedikit...\n" +
                "Aku masih bisa melihat senyum kakak di foto yang kubawa... Tolong selamatkan aku, Kak..."
            );
        }
    }

    @Override
    public boolean checkChapterCompletion(GameState state) {
        // Evaluate ending conditions based on decisions made in Chapter 5
        evaluateChapter5Endings(state);
        return state.isGameOver();
    }

    public void evaluateChapter5Endings(GameState state) {
        if (state.isGameOver()) return;

        // Check Ending 5: Open the Gates (Sanity == 0)
        if (state.getPlayer().getSanity() <= 0) {
            state.triggerEnding(new Ending(
                EndingType.ENDING_5_OPEN_THE_GATES,
                "Julian Mercer kehilangan akal sehatnya akibat beban moral yang tak tertahankan.\n" +
                "Layar terminal mengalami distorsi total: 'DIA HANYA KEDINGINAN, JULIAN. BUKAKAN PINTUNYA.'\n" +
                "Semua bilik isolasi terbuka serentak. Julian melepas jas medisnya, berjalan tenang ke Bilik 01,\n" +
                "dan memeluk Alice di tengah kerumunan The Hollow yang menembus rongga dadanya sambil tersenyum damai.\n\n" +
                ">> DETAK JANTUNG MANUSIA BERHENTI. DETAK KAYU DIMULAI.\n" +
                ">> STATUS FASILITAS: TERINFEKSI TOTAL. PROTOKOL LEMON SELESAI.",
                "Kehancuran kewarasan total; kematian di tengah keputusasaan terasa seperti kebebasan damai."
            ));
            return;
        }

        // Check True Ending: The First Spring (Ending 0)
        if (state.isNewGamePlus() &&
            state.getPlayer().getBribesAccepted() == 0 &&
            state.getPlayer().getTransfersDone() == 0 &&
            state.getPlayer().getSanity() >= 75 &&
            state.getPlayer().getMorality() >= 30 &&
            state.getPlayer().getCredits() >= 8500 &&
            state.getPlayer().isWarnedEvac() &&
            state.getPlayer().isSynthesizedVaccine() &&
            state.getPlayer().isBroadcastedTruth() &&
            alicePatient.getStatus() == Patient.PatientStatus.APPROVED &&
            vancePatient.getStatus() == Patient.PatientStatus.APPROVED) {

            state.triggerEnding(new Ending(
                EndingType.TRUE_ENDING_FIRST_SPRING,
                "Julian menyuntikkan dosis duplikasi kedua yang dipadukan dengan katalis murni ke Bilik 01.\n" +
                ">> SUBJECT: ALICE_MERCER | LIGNIFICATION INDEX: 28% -> 14% -> 04% -> 00% [CLEARED]\n" +
                ">> BIOMETRIC STATUS: HUMAN HEARTBEAT RESTORED (78 BPM).\n\n" +
                "Pintu baja Bilik 01 terbuka dengan desisan uap steril.\n" +
                "Alice melangkah keluar - pucat, gemetar, dengan urat hitam di tangannya yang perlahan memudar - lalu memeluk Julian erat.\n\n" +
                "ALICE: \"Kakak... hangat. Tangan kakak hangat...\"\n" +
                "JULIAN: \"Sudah selesai, Alice. Kita pulang.\"\n\n" +
                "Enam bulan kemudian, Dr. Vance dan jaringan relawan yang dipimpin Ibu Sarah Jenkins menyebarkan vaksin massal ke seluruh dunia.\n" +
                "Kabut mikro-selulosa larut oleh hujan musim semi pertama tahun 2054.\n" +
                "Terminal CMD tua Sektor 04 dimatikan selamanya:\n" +
                ">> SYSTEM SHUTDOWN. THE LEMON PROTOCOL: TERMINATED.",
                "Penebusan sejati melalui keteguhan moral, empati, dan pembelajaran dari kegagalan masa lalu."
            ));
            return;
        }

        // Check Ending 1: Ashes of Salvation (APPROVE Vance, LEMON Alice)
        if (vancePatient.getStatus() == Patient.PatientStatus.APPROVED &&
            alicePatient.getStatus() == Patient.PatientStatus.LEMONED) {

            state.triggerEnding(new Ending(
                EndingType.ENDING_1_ASHES_OF_SALVATION,
                "Julian menyadari pada 74% lignifikasi, Xylo-Serum biasa tidak akan mampu menyelamatkan Alice.\n" +
                "Ia memilih menyuntikkan serum pada Dr. Vance demi menyelamatkan masa depan umat manusia.\n" +
                "Sebelum insinerator mencapai 1.200°C, Alice berbisik lembut lewat interkom:\n\n" +
                "ALICE: \"Aku melihatnya, Kak... langitnya biru lagi, tidak ada kabut kuning... Terima kasih sudah menghentikanku sebelum aku menyakitimu, Kak Julian. Aku sayang Kakak...\"\n\n" +
                "Dr. Vance selamat dan memproduksi vaksin massal enam bulan kemudian. Dunia pulih, namun Julian menolak seluruh medali kehormatan.\n" +
                "Setiap malam ia duduk sendirian di depan layar terminal kosong, mengetik 'ALICE' tanpa pernah menekan Enter.",
                "Utilitarianisme tragis: menyelamatkan seluruh dunia dengan mengorbankan jiwa yang paling dicintai."
            ));
            return;
        }

        // Check Ending 2: The Half-Hollow (APPROVE Alice + Has Stabilizer-X + Sanity >= 25)
        if (alicePatient.getStatus() == Patient.PatientStatus.APPROVED &&
            state.getPlayer().hasStabilizerX() &&
            state.getPlayer().getSanity() >= 25) {
            state.triggerEnding(new Ending(
                EndingType.ENDING_2_THE_HALF_HOLLOW,
                "Julian mengabaikan Dr. Vance dan ancaman Vane, menyuntikkan satu-satunya serum dipadukan Stabilizer-X ilegal ke tubuh Alice.\n" +
                "Obat pasar gelap itu menahan rambatan parasit di angka 74%, tetapi terlambat memulihkan jaringan yang telah membatu.\n\n" +
                "Alice selamat dari kematian, namun separuh wajah, lengan, dan pita suaranya mengeras permanen menjadi kayu ek mati.\n" +
                "Ia kehilangan ingatan dan kemampuan bicara.\n" +
                "Julian menghabiskan sisa hidupnya di reruntuhan luar kota, merawat 'boneka kayu' bernapas yang hanya menatap kosong ke dinding.",
                "Hukuman atas kompromi moral: berhasil menyelamatkan raga orang terkasih, namun kehilangan jiwanya selamanya."
            ));
            return;
        }

        // Check Ending 3: The Wooden Embrace (APPROVE Alice without Stabilizer-X)
        if (alicePatient.getStatus() == Patient.PatientStatus.APPROVED && !state.getPlayer().hasStabilizerX()) {
            state.triggerEnding(new Ending(
                EndingType.ENDING_3_THE_WOODEN_EMBRACE,
                "Didorong oleh cinta yang membutakan akal sehat medis, Julian memberikan serum terakhir kepada Alice tanpa obat penstabil.\n" +
                "Mutasi parasit yang telah mengakar terlalu kuat bagi serum biasa. Tubuh Alice kejang hebat hingga tulangnya berderit patah,\n" +
                "bermutasi 100% menjadi The Hollow.\n\n" +
                "Makhluk itu mendobrak pintu baja Bilik 01. Julian tidak melarikan diri;\n" +
                "ia merentangkan tangan dan membiarkan makhluk yang pernah menjadi adiknya itu menerjang serta memeluknya\n" +
                "hingga akar kayu tajam menembus rongga dadanya.",
                "Tragedi cinta buta yang menolak realitas medis, berujung pada kehancuran bersama."
            ));
            return;
        }

        // If player approved Leo Vane, Vance dies and Alice is not saved properly
        if (leoPatient.getStatus() == Patient.PatientStatus.APPROVED) {
            state.triggerEnding(new Ending(
                EndingType.ENDING_1_ASHES_OF_SALVATION,
                "Julian mengalah pada ancaman Komandan Vane dan menyuntikkan serum terakhir ke Leo.\n" +
                "Detonator dilepaskan, namun mutasi Leo sudah terlalu jauh. Dr. Vance mati terinfeksi di koridor,\n" +
                "membawa serta formula vaksin ke liang lahat. Alice perlahan membatu di biliknya.\n" +
                "Julian duduk dalam keheningan benteng yang perlahan runtuh.",
                "Menyerah pada intimidasi kekuasaan hanya menghasilkan kehancuran yang tertunda."
            ));
        }
    }

    @Override
    public void onChapterComplete(GameState state) {
        setCompleted(true);
    }
}
