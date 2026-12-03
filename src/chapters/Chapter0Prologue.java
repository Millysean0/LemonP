package chapters;

import characters.InfectedPatient;
import characters.Patient;
import characters.Player;
import core.GameState;
import core.Terminal;
import utils.ConsoleFormatter;

/**
 * Chapter 0: Prologue - Desember 2052: Sumpah di Balik Kaca.
 * Introduces Julian Mercer's personal motivation (saving his sick sister Alice in District Outer),
 * the moral interview with Director Marcus Thorne, and an interactive tutorial on triage controls.
 */
public class Chapter0Prologue extends Chapter {

    public Chapter0Prologue() {
        super(
            0,
            "Desember 2052",
            "Prolog: Sumpah di Balik Kaca",
            "Gedung Rekrutmen Vespera-Biotech, Pintu Gerbang Sektor 04.\n" +
            "Julian Mercer duduk di hadapan Direktur Marcus Thorne demi mendapatkan posisi Petugas Triase #04-K.\n" +
            "Gaji 1.200 CR dan izin transfer logistik resmi sangat ia butuhkan demi membeli filter udara HEPA-9 bagi Alice di Distrik Luar.",
            "Mercer, posisi ini bukan untuk orang berhati lemah. Kau adalah penyaring terakhir antara manusia\n" +
            "dan The Hollow. Kerjakan simulasi latihan ini untuk membuktikan kemampuanmu sebelum resmi dilantik.",
            1,
            "Kak Julian... hari ini salju pertama turun di Distrik Luar. Kabut kuningnya jadi makin dingin, sampai menembus celah jendela kayu kita.\n" +
            "Tadi Alice sempat batuk-batuk lagi waktu menyapu lantai, tapi tenang saja, Alice sudah pakai syal tebal peninggalan Ibu.\n\n" +
            "Alice doakan wawancara kerja Kakak di benteng Vespera-Biotech hari ini lancar ya! Kalau Kakak diterima dan kita bisa beli Filter HEPA-9,\n" +
            "Alice janji bakal rajin minum obat biar kita bisa gambar burung gereja bareng lagi seperti dulu.\n" +
            "Kakak itu satu-satunya pahlawan yang Alice punya. Alice selalu percaya sama Kakak. ~ Alice"
        );

        // Tutorial Patient: Subjek Latihan #0001
        InfectedPatient marcus = new InfectedPatient(
            "Marcus Boyd (Subjek Uji)",
            "#0001",
            29,
            "Relawan Korps Sipil",
            37.9,
            92,
            22,
            "Bilik Simulasi",
            "Petugas... saya hanya tergores ranting spora saat membantu evakuasi warga minggu lalu. Saya masih bisa berpikir jernih... tolong selamatkan saya...",
            "Relawan sipil yang secara sukarela masuk ke bilik simulasi triase untuk sertifikasi kelayakan protokol medis.",
            "Simulasi Paparan Spora Lapangan (Infeksi Dini)"
        );
        marcus.setDialogueBranches(
            "Saya bertugas di Sektor 02 saat angin kuning bertiup kencang. Ranting kayu kering menggores lengan saya sebelum saya sempat memakai sarung tangan.",
            "Terima kasih sudah mendengarkan saya, Petugas... Istri saya sedang menunggu di barak sipil. Tolong jangan biarkan saya berakhir di ruang abu...",
            "Saya tidak menyuntikkan anestesi apa pun! Anda bisa lihat sendiri di sensor biometrik—detak jantung saya normal, lignifikasi saya masih 22%!"
        );
        addPatient(marcus);

        addComms("[PANDUAN TUTORIAL OPERATOR #04-K]:\n" +
                 "1. Tekan [V] untuk memindai biometrik (Suhu, Detak Jantung, % Lignifikasi).\n" +
                 "2. Tekan [I] untuk memeriksa berkas sosial & pengakuan pasien.\n" +
                 "3. Tekan [O] untuk mendengarkan audio interkom bilik isolasi.\n" +
                 "4. Tekan [N] untuk membuka Buku Catatan & Arsip Rekam Medis.\n" +
                 "5. Tekan [A] untuk menyuntikkan Xylo-Serum jika lignifikasi <= 45%!\n" +
                 "6. Tekan [S] untuk menyimpan permainan ke file save kapan saja.");
    }

    /**
     * Plays the narrative visual novel interview scene between Julian Mercer and Director Marcus Thorne.
     */
    public void playPrologueInterview(Terminal terminal, Player player) {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("PROLOG: SUMPAH DI BALIK KACA // DESEMBER 2052");
        System.out.println(ConsoleFormatter.system("LOKASI: Gedung Rekrutmen Vespera-Biotech, Pintu Gerbang Sektor 04"));
        System.out.println(ConsoleFormatter.narrative(
            "\nDi luar dinding baja tebal benteng Sektor 04, badai salju bercampur kabut spora kuning (Pine Rot)\n" +
            "menerpa jendela lantai 12 dengan lolongan sunyi.\n\n" +
            "Di Distrik Luar yang miskin dan tak berpelindung, adikmu Alice (17 tahun) terbaring di ranjang sempit.\n" +
            "Paru-parunya yang lemah terserang asma kronis dan tercekik partikel kayu busuk.\n" +
            "Satu-satunya harapan agar Alice bertahan hidup adalah unit penyaring udara darurat Filter HEPA-9\n" +
            "dan obat pembersih paru-paru. Harganya mahal, dan hanya staf resmi Vespera-Biotech yang memiliki\n" +
            "izin legal untuk mengirimkan paket logistik medis melintasi pos penjagaan garnisun.\n\n" +
            "Karena itulah kau berada di sini, Julian Mercer. Melamar menjadi Petugas Triase Sektor 04 (#04-K)."
        ));
        ConsoleFormatter.printDivider('-', 76, ConsoleFormatter.GREEN);
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk melangkah ke meja wawancara..."));
        terminal.readInput();

        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("WAWANCARA PENUGASAN: DIREKTUR MARCUS THORNE");
        System.out.println(ConsoleFormatter.narrative(
            "Kau duduk di depan meja logam hitam yang dingin. Di hadapanmu, Direktur Marcus Thorne\n" +
            "menatap berkas riwayat hidupmu dengan mata tajam tanpa emosi. Di kerah jasnya tersemat pin perak Vespera.\n"
        ));
        System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
        System.out.println(ConsoleFormatter.narrative(
            "\"Julian Mercer. Tiga puluh satu tahun. Mantan asisten riset farmakologi klinis.\n" +
            "Catatan akademikmu rapi. Bersih dari asosiasi serikat buruh terlarang.\n\n" +
            "Tapi ketahuilah satu hal, Mercer: ruangan triase di Sektor 04 bukan klinik amal.\n" +
            "Kita hidup di dunia di mana pohon induk memangsa peradaban manusia dari tulang hingga otak.\n" +
            "Xylo-Serum adalah getah sintetis paling mahal di bumi ini, dan pasokan kita amat sangat terbatas.\""
        ));
        System.out.println(ConsoleFormatter.narrative(
            "\nThorne mencondongkan tubuhnya ke depan, mengetuk meja dengan pulpen baja:\n"
        ));
        System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
        System.out.println(ConsoleFormatter.narrative(
            "\"Jika seorang pasien datang merangkak dengan lignifikasi 46% - hanya 1% di atas batas regulasi -\n" +
            "dan dia menangis memohon belas kasihanmu sambil memegang foto keluarganya...\n" +
            "Apa yang akan kau lakukan, Mercer?\""
        ));

        ConsoleFormatter.printDivider('=', 76, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.phosphor("PILIHAN JAWABAN ANDA:"));
        System.out.println(ConsoleFormatter.narrative("  [1] \"Saya akan mematuhi Protokol Lemon. Menarik tuas pembakar plasma 1.200°C.\""));
        System.out.println(ConsoleFormatter.narrative("  [2] \"Saya di sini hanya demi Alice. Apapun regulasi benteng, saya akan jalankan demi keselamatannya.\""));
        System.out.println(ConsoleFormatter.narrative("  [3] \"Saya adalah petugas medis. Saya akan melihat apakah masih ada peluang untuk menyelamatkannya.\""));
        ConsoleFormatter.printDivider('=', 76, ConsoleFormatter.CYAN);
        System.out.print(ConsoleFormatter.phosphor("Pilihan Anda [1-3]: "));

        String choice = terminal.readInput();
        if (choice == null) choice = "1";
        choice = choice.trim();

        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("EVALUASI DIREKTUR THORNE");

        if (choice.equals("2")) {
            player.modifyMorality(5);
            System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
            System.out.println(ConsoleFormatter.narrative(
                "Thorne tersenyum tipis dan menyandarkan punggungnya ke kursi.\n\n" +
                "\"Kejujuran yang dingin. Bagus. Aku lebih percaya pada manusia yang digerakkan oleh komitmen pribadi\n" +
                "daripada idealis munafik yang bersumpah atas nama kemanusiaan semu.\n" +
                "Selama kau menjalankan triase sesuai angka dan tidak memboroskan serum benteng,\n" +
                "gaji 1.200 Kreditmu dan paket filter udara untuk adikmu akan kukirimkan setiap bulan tepat waktu.\""
            ));
        } else if (choice.equals("3")) {
            player.modifyMorality(10);
            System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
            System.out.println(ConsoleFormatter.narrative(
                "Thorne mendengus sinis, matanya menyipit dingin.\n\n" +
                "\"Jawaban naif khas orang luar dinding benteng. Di atas 45%, serabut kayu telah menembus lobus frontalis.\n" +
                "Memberinya serum murni hanya memperpanjang penderitaan monster kayu di dalam tengkoraknya.\n" +
                "Tapi kau akan segera paham. Realitas di balik kaca bilik isolasi akan mendewasakan idealismu.\""
            ));
        } else {
            player.modifyMorality(-5);
            System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
            System.out.println(ConsoleFormatter.narrative(
                "Thorne mengangguk mantap, puas mendengar jawabanmu.\n\n" +
                "\"Tepat sekali. Disiplin moral adalah pondasi yang menjaga benteng ini tidak runtuh dari dalam.\n" +
                "Di bilik triase, belas kasihan tanpa dasar sains adalah bentuk pembunuhan terselubung terhadap warga sehat.\""
            ));
        }

        System.out.println(ConsoleFormatter.narrative(
            "\nThorne menatap formulir kontrakmu sekali lagi sebelum bertanya dengan nada rendah:\n"
        ));
        System.out.println(ConsoleFormatter.system("DIREKTUR THORNE:"));
        System.out.println(ConsoleFormatter.narrative(
            "\"Satu pertanyaan terakhir, Mercer. Adikmu, Alice, tinggal di Blok C-14 Distrik Luar.\n" +
            "Jika suatu hari nanti protokol ini menuntutmu memilih antara tugas negara dan darah dagingmu sendiri...\n" +
            "apakah tanganmu akan gemetar?\""
        ));
        ConsoleFormatter.printDivider('-', 76, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.narrative("  [1] \"Tugas dan protokol tetap di atas segalanya, Direktur.\""));
        System.out.println(ConsoleFormatter.narrative("  [2] \"Saya akan tetap bekerja sesuai aturan, selama Alice aman.\""));
        System.out.print(ConsoleFormatter.phosphor("Pilihan Anda [1-2]: "));
        String choice2 = terminal.readInput();
        if (choice2 != null && choice2.trim().equals("2")) {
            player.modifyMorality(5);
        } else {
            player.modifyMorality(-5);
        }

        System.out.println(ConsoleFormatter.narrative(
            "\nThorne menekan saklar merah di konsol meja. Dinding di sebelah kiri perlahan bergeser terbuka,\n" +
            "menampakkan ruang triase berlampu hijau fosfor dengan bilik isolasi berlapis kaca anti-ledakan."
        ));
        System.out.println(ConsoleFormatter.system("\nDIREKTUR THORNE:"));
        System.out.println(ConsoleFormatter.narrative(
            "\"Sebelum kontrak dinasmu kucap resmi dan kau bertugas per 1 Januari 2053,\n" +
            "kau harus lulus Ujian Simulasi Praktik Triase.\n" +
            "Di Bilik Simulasi telah menunggu Subjek Uji #0001: Marcus Boyd, seorang relawan sipil terinfeksi ringan.\n" +
            "Tunjukkan padaku bagaimana kau memeriksa biometriknya dan mengambil keputusan yang sah!\""
        ));

        ConsoleFormatter.printDivider('-', 76, ConsoleFormatter.GREEN);
        System.out.println(ConsoleFormatter.phosphor("[SISTEM TRIASE SEKTOR 04 DIAKTIFKAN - MODE TUTORIAL INTERAKTIF]"));
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk duduk di kursi Operator #04-K..."));
        terminal.readInput();
        ConsoleFormatter.clearScreen();
    }

    @Override
    public void onChapterStart(GameState state) {
        // Player receives starting salary
        state.getPlayer().setCredits(1200);
    }

    @Override
    public boolean checkChapterCompletion(GameState state) {
        for (Patient p : getPatients()) {
            if (!p.isProcessed()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void onChapterComplete(GameState state) {
        setCompleted(true);
    }
}
