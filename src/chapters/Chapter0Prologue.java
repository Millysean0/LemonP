package chapters;

import characters.InfectedPatient;
import characters.Patient;
import characters.Player;
import core.ActionPanel;
import core.GameState;
import core.Terminal;
import java.util.Arrays;
import java.util.Collections;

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
            "Saya tidak menyuntikkan anestesi apa pun! Anda bisa lihat sendiri di sensor biometrik - detak jantung saya normal, lignifikasi saya masih 22%!"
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
     * Plays the narrative visual novel interview scene between Julian Mercer and Director Marcus Thorne
     * using the unified 4-zone That's Not My Neighbor workstation layout.
     */
    public void playPrologueInterview(Terminal terminal, Player player) {
        // Scene 1: Alice & Motivation
        ActionPanel.promptStoryChoice(
            terminal,
            player,
            "PROLOG: SUMPAH DI BALIK KACA (DESEMBER 2052)",
            "ALICE MERCER",
            "[DISTRIK LUAR]",
            ActionPanel.PORTRAIT_ALICE,
            "ALICE: \"Kak Julian... hari ini salju pertama turun di Distrik Luar. Kabut kuningnya makin dingin sampai masuk ke kamar. Alice doakan wawancara Kakak di benteng Vespera lancar ya... supaya kita bisa beli Filter HEPA-9.\"",
            "LOKASI: Gedung Rekrutmen Vespera-Biotech, Pintu Gerbang Sektor 04.\n" +
            "MOTIVASI: Adikmu, Alice (17 th), menderita asma kronis akibat kabut spora kuning.\n" +
            "Hanya staf resmi Vespera-Biotech yang memiliki izin mengirim logistik Filter HEPA-9 ke Distrik Luar.",
            Collections.singletonList("Masuk ke ruang wawancara Direktur Marcus Thorne")
        );

        // Scene 2: Thorne's First Question (45% Rule)
        int c1 = ActionPanel.promptStoryChoice(
            terminal,
            player,
            "PROLOG: WAWANCARA PENUGASAN (DESEMBER 2052)",
            "DIREKTUR THORNE",
            "[PEWAWANCARA]",
            ActionPanel.PORTRAIT_THORNE,
            "THORNE: \"Julian Mercer, 31 tahun. Catatan akademikmu bersih. Tapi ketahuilah: Sektor 04 bukan klinik amal. Jika seorang pasien datang dengan lignifikasi 46% - hanya 1% di atas batas regulasi - dan dia menangis memohon sambil memegang foto keluarganya... apa yang akan kau lakukan?\"",
            "PEWAWANCARA: Direktur Marcus Thorne (Kepala Operasi Sektor 04).\n" +
            "POSISI DILAMAR: Operator Triase Medis #04-K (Gaji: 1.200 CR / bulan).\n" +
            "ATURAN DASAR: Lignifikasi <= 45% diberi Xylo-Serum. > 45% dimusnahkan (Protokol Lemon).",
            Arrays.asList(
                "\"Saya akan mematuhi Protokol Lemon. Menarik tuas pembakar plasma 1.200 C.\"",
                "\"Saya di sini demi Alice. Regulasi apa pun akan saya jalankan demi keselamatannya.\"",
                "\"Saya petugas medis. Saya akan melihat apakah masih ada peluang menyelamatkannya.\""
            )
        );

        String thorneReaction;
        if (c1 == 2) {
            player.modifyMorality(5);
            thorneReaction = "THORNE: \"Kejujuran yang dingin. Bagus. Selama kau bekerja sesuai angka, gaji 1.200 CR dan filter untuk adikmu akan kukirim tepat waktu. Satu pertanyaan lagi: jika suatu hari tugas menuntutmu memilih antara negara dan darah dagingmu, apakah tanganmu akan gemetar?\"";
        } else if (c1 == 3) {
            player.modifyMorality(10);
            thorneReaction = "THORNE: \"Jawaban naif khas orang luar dinding. Di atas 45%, akar kayu sudah menembus otak. Realitas di balik kaca akan mendewasakanmu. Satu pertanyaan terakhir: jika tugas menuntutmu memilih antara negara dan adikmu Alice, apakah tanganmu akan gemetar?\"";
        } else {
            player.modifyMorality(-5);
            thorneReaction = "THORNE: \"Tepat sekali. Disiplin moral adalah pondasi benteng ini. Belas kasihan tanpa sains adalah pembunuhan. Satu pertanyaan terakhir: jika suatu hari tugas menuntutmu memilih antara negara dan adikmu Alice, apakah tanganmu akan gemetar?\"";
        }

        // Scene 3: Thorne's Second Question (Alice)
        int c2 = ActionPanel.promptStoryChoice(
            terminal,
            player,
            "PROLOG: EVALUASI SUMPAH #04-K",
            "DIREKTUR THORNE",
            "[EVALUASI]",
            ActionPanel.PORTRAIT_THORNE,
            thorneReaction,
            "CATATAN PSIKOLOGIS: Direktur Thorne sedang menguji ketahanan mentalmu.\n" +
            "Pilihanmu di prolog akan membentuk skor Moralitas awal Julian Mercer.",
            Arrays.asList(
                "\"Tugas dan protokol negara tetap di atas segalanya, Direktur.\"",
                "\"Saya akan bekerja sesuai aturan, selama keselamatan Alice terjamin.\""
            )
        );
        if (c2 == 2) {
            player.modifyMorality(5);
        } else {
            player.modifyMorality(-5);
        }

        // Scene 4: Entering Simulation Console
        ActionPanel.promptStoryChoice(
            terminal,
            player,
            "PROLOG: UJIAN SIMULASI PRAKTIK TRIASE",
            "DIREKTUR THORNE",
            "[SERTIFIKASI]",
            ActionPanel.PORTRAIT_THORNE,
            "THORNE: \"Cukup bicaranya. Di Bilik Simulasi telah menunggu Subjek Uji #0001: Marcus Boyd. Periksa biometriknya [V], buka berkasnya [I], ajak bicara lewat interkom [O], lalu ambil keputusan yang sah!\"",
            "PANDUAN TUTORIAL INTERAKTIF:\n" +
            "1. Gunakan [W/S] atau Panah Atas/Bawah + [Enter] untuk memilih menu di kanan.\n" +
            "2. Cek Biometrik [V], Berkas [I], Obrol [O], lalu Suntik [E] jika lignifikasi <= 45%.",
            Collections.singletonList("Duduk di kursi Operator #04-K dan mulai simulasi!")
        );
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
