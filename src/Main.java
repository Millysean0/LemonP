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

        Scanner scanner = new Scanner(System.in);

        boolean inMenu = true;
        while (inMenu) {
            boolean hasSave = SaveManager.hasActiveSave();
            boolean ngPlusUnlocked = SaveManager.isNgPlusEligible();

            ConsoleFormatter.clearScreen();
            System.out.println(ConsoleFormatter.phosphor(ConsoleFormatter.getBootBanner()));
            System.out.println(ConsoleFormatter.system("PILIH MODE INISIASI SISTEM:"));

            int menuIndex = 1;
            int optLoad = -1;
            int optNewGame = -1;
            int optNgPlus = -1;
            int optHelp = -1;
            int optExit = -1;

            if (hasSave) {
                optLoad = menuIndex++;
                System.out.println(ConsoleFormatter.phosphor(String.format("  %d. Lanjutkan Permainan (Load Game)", optLoad)));
                System.out.println(ConsoleFormatter.faint(String.format("     -> [%s]", SaveManager.getActiveSaveSummary())));
            }

            optNewGame = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("  %d. Mulai Permainan Baru (Standard Triage Run)", optNewGame)));

            if (ngPlusUnlocked) {
                optNgPlus = menuIndex++;
                System.out.println(ConsoleFormatter.alert(String.format("  %d. Mulai NEW GAME+ (Temporal Recall // Unlocks True Ending: The First Spring)", optNgPlus)));
            }

            optHelp = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("  %d. Panduan Panel Kontrol & Special Keys", optHelp)));

            optExit = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("  %d. Keluar", optExit)));

            System.out.print(ConsoleFormatter.phosphor(String.format("\nMasukkan Pilihan [1-%d]: ", menuIndex - 1)));

            String choiceStr = scanner.nextLine().trim();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException ignored) {}

            if (choice == optLoad && hasSave) {
                ConsoleFormatter.clearScreen();
                Game game = new Game(false, true, scanner);
                game.start();
                inMenu = true; // Return to main menu after game finishes
            } else if (choice == optNewGame) {
                ConsoleFormatter.clearScreen();
                Game game = new Game(false, false, scanner);
                game.start();
                inMenu = true;
            } else if (choice == optNgPlus && ngPlusUnlocked) {
                ConsoleFormatter.clearScreen();
                Game game = new Game(true, false, scanner);
                game.start();
                inMenu = true;
            } else if (choice == optHelp) {
                ConsoleFormatter.clearScreen();
                System.out.println(ConsoleFormatter.system("=== PANDUAN PANEL KONTROL & SPECIAL KEYS ==="));
                System.out.println(ConsoleFormatter.narrative(
                    "Anda adalah Julian Mercer (#04-K), petugas triase medis di Benteng Sektor 04 (tahun 2053).\n" +
                    "Terminal dilengkapi PANEL PILIHAN TINDAKAN interaktif bergaya Visual Novel:\n\n" +
                    "  * [W / S] atau [Panah Atas / Bawah] : Sorot pilihan tindakan pada panel\n" +
                    "  * [Tab / < / >] atau [1 / 2]        : Ganti target bilik pasien\n" +
                    "  * [Enter]                           : Eksekusi tindakan yang sedang disorot [>]\n" +
                    "  * [N] / [C] (CATATAN)               : Buka Arsip Catatan Medis, Surat Alice, & Intel Rahasia\n" +
                    "  * [S] (SIMPAN)                      : Simpan kemajuan permainan (Save Game)\n" +
                    "  * [V] (CHECK VITALS)                : Periksa biometrik & persentase lignifikasi\n" +
                    "  * [I] (INSPECT)                     : Buka berkas riwayat pasien\n" +
                    "  * [O] (OBROL / INTERKOM)            : Dengarkan audio bilik isolasi\n" +
                    "  * [A] (APPROVE)                     : Suntikkan 1 dosis Xylo-Serum (jika <= 45%)\n" +
                    "  * [L] (LEMON)                       : Aktifkan pembakar plasma 1.200 C (jika > 45%)\n" +
                    "  * [X] (NEXT)                        : Selesaikan triase & pindah ke bulan berikutnya\n" +
                    "\n(Catatan: Anda juga tetap dapat mengetikkan perintah teks langsung jika diinginkan).\n"
                ));
                System.out.print(ConsoleFormatter.phosphor("Tekan Enter untuk kembali ke menu utama..."));
                scanner.nextLine();
            } else if (choice == optExit) {
                ConsoleFormatter.clearScreen();
                System.out.println(ConsoleFormatter.system("Sistem dimatikan. Sampai jumpa, Operator Mercer."));
                return;
            }
        }
    }
}
