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
            "ALICE: \"Kak Julian... salju pertama turun hari ini, dingin banget sampai masuk ke celah jendela. Tadi aku batuk lagi, tapi aku udah pakai syal Ibu kok. Semangat ya wawancara kerjanya! Kalau Kakak diterima dan kita kebeli Filter HEPA-9, kita gambar burung gereja bareng lagi kayak dulu ya.\"",
            "LOKASI: Gedung Rekrutmen Vespera-Biotech, Pintu Gerbang Sektor 04.\n" +
            "MOTIVASI: Alice (17 th) mengidap asma kronis di tengah kabut spora kuning.\n" +
            "Hanya staf resmi Vespera-Biotech yang boleh mengirim Filter HEPA-9 ke Distrik Luar.",
            Collections.singletonList("Tarik napas, lalu masuk ke ruang wawancara Thorne")
        );

        // Scene 2: Thorne's First Question (45% Rule)
        int c1 = ActionPanel.promptStoryChoice(
            terminal,
            player,
            "PROLOG: WAWANCARA PENUGASAN (DESEMBER 2052)",
            "DIREKTUR THORNE",
            "[PEWAWANCARA]",
            ActionPanel.PORTRAIT_THORNE,
            "THORNE: \"Julian Mercer, 31 tahun. Berkasmu bersih. Tapi dengar baik-baik: Sektor 04 bukan klinik amal. Kalau ada pasien merangkak masuk dengan lignifikasi 46% - cuma 1% di atas batas - lalu dia menangis sambil memeluk foto anaknya... apa yang bakal kau lakukan?\"",
            "PEWAWANCARA: Direktur Marcus Thorne (Kepala Operasi Sektor 04).\n" +
            "POSISI: Operator Triase Medis #04-K (Gaji: 1.200 CR / bulan).\n" +
            "ATURAN: Lignifikasi <= 45% diberi Xylo-Serum. > 45% wajib dimusnahkan (Lemon).",
            Arrays.asList(
                "\"Saya ikut aturan. Saya tarik tuas pembakar 1.200 C.\"",
                "\"Saya di sini cuma demi Alice. Apa pun perintahnya, saya jalankan.\"",
                "\"Saya cek dulu. Kalau masih ada harapan, saya nggak asal bakar.\""
            )
        );

        String thorneReaction;
        if (c1 == 2) {
            player.modifyMorality(5);
            thorneReaction = "THORNE: \"Jujur sekali. Bagus, aku lebih percaya orang yang bekerja demi seseorang daripada idealis munafik. Selama angkanya rapi, gaji 1.200 CR dan filter adikmu aman. Tapi jawab jujur: kalau suatu hari tugas memaksamu memilih antara benteng dan adikmu, tanganmu bakal gemetar nggak?\"";
        } else if (c1 == 3) {
            player.modifyMorality(10);
            thorneReaction = "THORNE: \"Naif sekali, persis orang luar dinding. Di atas 45%, akar kayu sudah melilit otak. Memberinya serum cuma menyiksa mereka. Tapi biar kaca isolasi yang mendidikmu nanti. Jawab satu hal lagi: kalau suatu hari kau harus memilih antara tugas dan adikmu Alice, tanganmu bakal gemetar?\"";
        } else {
            player.modifyMorality(-5);
            thorneReaction = "THORNE: \"Dingin dan tepat. Belas kasihan tanpa dasar sains cuma membunuh warga yang sehat. Sekarang satu pertanyaan terakhir: kalau suatu hari tugas menuntutmu memilih antara protokol negara dan adikmu Alice, apakah tanganmu bakal gemetar?\"";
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
            "Jawabanmu di prolog menentukan skor Moralitas awal Julian Mercer.",
            Arrays.asList(
                "\"Protokol tetap nomor satu, Direktur. Saya profesional.\"",
                "\"Saya jalankan semua aturan, asal Alice tetap selamat.\""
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
            "THORNE: \"Cukup bicaranya. Di Bilik Simulasi sudah ada Subjek #0001: Marcus Boyd. Cek biometriknya [V], buka berkasnya [I], ajak ngobrol lewat interkom [O], lalu ambil keputusan sebelum saya tanda tangani kontrakmu.\"",
            "TUTORIAL SINGKAT:\n" +
            "- Gunakan [W/S] atau Panah + [Enter] untuk memilih menu di kanan.\n" +
            "- Cek Biometrik [V], Berkas [I], Obrol [O], lalu Suntik [E] jika <= 45%.",
            Collections.singletonList("Duduk di konsol #04-K dan mulai ujian simulasi")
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
