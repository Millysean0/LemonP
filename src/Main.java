import core.Game;
import utils.ConsoleFormatter;
import utils.SaveManager;
import java.util.Scanner;

/**
 * Main application launcher for The Lemon Protocol.
 * Platform: Console / CLI (Java 17+)
 */
public class Main {
    public static void main(String[] args) {
        // Enable ANSI escape sequence rendering on Windows terminal if supported
        try {
            new ProcessBuilder("cmd", "/c", "echo.").inheritIO().start().waitFor();
        } catch (Exception ignored) {}

        boolean ngPlusUnlocked = SaveManager.isNgPlusEligible();

        System.out.println(ConsoleFormatter.phosphor(ConsoleFormatter.getBootBanner()));
        System.out.println(ConsoleFormatter.system("PILIH MODE INISIASI SISTEM:"));
        System.out.println(ConsoleFormatter.narrative("  1. Mulai Permainan Baru (Standard Triage Run)"));
        if (ngPlusUnlocked) {
            System.out.println(ConsoleFormatter.alert("  2. Mulai NEW GAME+ (Temporal Recall // Unlocks True Ending: The First Spring)"));
        } else {
            System.out.println(ConsoleFormatter.faint("  2. [TERKUNCI] New Game+ (Tamatkan Ending 1 & Ending 2 untuk membuka)"));
        }
        System.out.println(ConsoleFormatter.narrative("  3. Panduan Singkat"));
        System.out.println(ConsoleFormatter.narrative("  4. Keluar"));
        System.out.print(ConsoleFormatter.phosphor("\nMasukkan Pilihan [1-4]: "));

        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine().trim();

        boolean runNgPlus = false;

        if (choice.equals("2")) {
            if (ngPlusUnlocked) {
                runNgPlus = true;
                System.out.println(ConsoleFormatter.alert("\n[MEMORI TEMPORAL DIAKTIFKAN. MEMULAI SIKLUS NEW GAME+...]\n"));
            } else {
                System.out.println(ConsoleFormatter.warning("\nMode New Game+ masih terkunci! Memulai permainan standar...\n"));
            }
        } else if (choice.equals("3")) {
            System.out.println(ConsoleFormatter.system("\n=== PANDUAN SINGKAT ==="));
            System.out.println(ConsoleFormatter.narrative(
                "Anda adalah Julian Mercer (#04-K), petugas triase medis di Benteng Sektor 04 (tahun 2053).\n" +
                "Tugas Anda adalah memeriksa pasien yang terinfeksi 'Timber Heart' dan memutuskan nasib mereka:\n" +
                "  • APPROVE [#ID] : Suntikkan Xylo-Serum (kuota sangat terbatas tiap bulan)\n" +
                "  • LEMON [#ID]   : Musnahkan subjek dengan insinerator 1.200°C jika infeksi > 45%\n" +
                "  • INSPECT [#ID] : Analisis riwayat dan latar belakang pasien\n" +
                "  • SCAN_VITALS   : Cek suhu tubuh, detak jantung, dan % lignifikasi\n" +
                "  • MONITOR_CELL  : Dengarkan interkom bilik isolasi\n" +
                "  • MSG_ALICE     : Baca kabar adik Anda di Distrik Karantina Luar\n" +
                "  • NEXT          : Lanjut ke bulan berikutnya setelah semua pasien diproses\n" +
                "Ketik 'HELP' di dalam terminal untuk melihat perintah selengkapnya.\n"
            ));
            System.out.print(ConsoleFormatter.phosphor("Tekan Enter untuk memulai permainan..."));
            scanner.nextLine();
        } else if (choice.equals("4")) {
            System.out.println(ConsoleFormatter.system("Sistem dimatikan. Sampai jumpa."));
            return;
        }

        Game game = new Game(runNgPlus, scanner);
        game.start();
    }
}
