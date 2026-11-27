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
            System.out.println(ConsoleFormatter.system("\n=== PANDUAN PANEL KONTROL & SPECIAL KEYS ==="));
            System.out.println(ConsoleFormatter.narrative(
                "Anda adalah Julian Mercer (#04-K), petugas triase medis di Benteng Sektor 04 (tahun 2053).\n" +
                "Kini terminal dilengkapi PANEL PILIHAN TINDAKAN interaktif tanpa perlu mengetik manual:\n\n" +
                "  • [↑] / [↓] atau [W / S]   : Sorot pilihan tindakan pada panel\n" +
                "  • [←] / [→] atau [Tab]     : Ganti target bilik pasien\n" +
                "  • [Enter] / [Spasi]        : Eksekusi tindakan yang sedang disorot [▶]\n" +
                "  • [N] / [C] (CATATAN)      : Buka Arsip Catatan Medis, Surat Alice, & Intel Rahasia\n" +
                "  • [V] (CHECK VITALS)       : Periksa biometrik & persentase lignifikasi\n" +
                "  • [I] (INSPECT)            : Buka berkas riwayat pasien\n" +
                "  • [O] (OBROL / INTERKOM)   : Dengarkan audio bilik isolasi\n" +
                "  • [A] (APPROVE)            : Suntikkan 1 dosis Xylo-Serum\n" +
                "  • [L] (LEMON)              : Aktifkan pembakar plasma 1.200°C\n" +
                "  • [X] (NEXT)               : Selesaikan triase & pindah ke bulan berikutnya\n" +
                "\n(Catatan: Anda juga tetap dapat mengetikkan perintah teks langsung jika diinginkan).\n"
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
