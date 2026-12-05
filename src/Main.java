import core.Game;
import utils.ConsoleFormatter;
import utils.SaveManager;
import java.util.Scanner;

/**
 * Main application launcher for The Lemon Protocol.
 * Platform: Console / CLI (Java 17+) and Windows Executable.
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
            System.out.println(ConsoleFormatter.faint("  Selamat datang di Posko Triase Medis Sektor 04. Nasib benteng dan Alice ada di tanganmu."));
            ConsoleFormatter.printDivider('=', 84, ConsoleFormatter.GREEN);
            System.out.println(ConsoleFormatter.system("  MENU UTAMA // PILIH MODE INISIASI:"));
            ConsoleFormatter.printDivider('-', 84, ConsoleFormatter.GRAY);

            int menuIndex = 1;
            int optLoad = -1;
            int optNewGame = -1;
            int optNgPlus = -1;
            int optHelp = -1;
            int optExit = -1;

            if (hasSave) {
                optLoad = menuIndex++;
                System.out.println(ConsoleFormatter.phosphor(String.format("   [%d] Lanjutkan Permainan (Load Game)", optLoad)));
                System.out.println(ConsoleFormatter.faint(String.format("       -> %s", SaveManager.getActiveSaveSummary())));
            }

            optNewGame = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("   [%d] Mulai Permainan Baru (Prolog -> Chapter 1-5)", optNewGame)));

            if (ngPlusUnlocked) {
                optNgPlus = menuIndex++;
                System.out.println(ConsoleFormatter.alert(String.format("   [%d] Mulai NEW GAME+ (Temporal Recall // True Ending Route)", optNgPlus)));
            }

            optHelp = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("   [%d] Panduan Kontrol & Mekanisme Sanity/Morality", optHelp)));

            optExit = menuIndex++;
            System.out.println(ConsoleFormatter.narrative(String.format("   [%d] Keluar dari Terminal", optExit)));

            ConsoleFormatter.printDivider('=', 84, ConsoleFormatter.GREEN);
            System.out.print(ConsoleFormatter.phosphor(String.format("  Masukkan Pilihan [1-%d]: ", menuIndex - 1)));

            if (!scanner.hasNextLine()) {
                return;
            }
            String choiceStr = scanner.nextLine().trim();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException ignored) {}

            if (choice == optLoad && hasSave) {
                ConsoleFormatter.clearScreen();
                Game game = new Game(false, true, scanner);
                game.start();
                inMenu = true;
            } else if (choice == optNewGame) {
                ConsoleFormatter.animateTransition("INISIASI TERMINAL SEKTOR 04");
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
                ConsoleFormatter.printHeader("PANDUAN KONTROL & MEKANISME TRIASE");
                System.out.println(ConsoleFormatter.narrative(
                    "Anda adalah Julian Mercer (#04-K), petugas triase medis di Benteng Sektor 04 (tahun 2053).\n" +
                    "Antarmuka terminal dirancang menyerupai pos pemeriksaan karantina:\n\n" +
                    "  * KIRI POJOK   : Jendela observasi karakter pasien & status bilik.\n" +
                    "  * SEBELAHNYA   : Kotak obrolan interkom langsung dengan pasien.\n" +
                    "  * TENGAH       : Detail informasi medis, berkas riwayat, dan log sistem.\n" +
                    "  * UJUNG KANAN  : Menu tindakan yang digerakkan dengan Arrow / WASD + Enter.\n\n" +
                    "KONTROL NAVIGASI:\n" +
                    "  * [W / S] atau [Panah Atas / Bawah] : Gerakkan kursor menu ke atas / bawah\n" +
                    "  * [A / D] atau [Panah Kiri / Kanan] : Ganti bilik pasien (Kiri / Kanan)\n" +
                    "  * [Enter]                           : Eksekusi tindakan yang sedang disorot [>]\n" +
                    "  * Shortcut Cepat                    : [V] Vitals | [I] Berkas | [O] Obrol | [E] Approve\n" +
                    "                                        [L] Lemon  | [N] Catatan | [G] Save  | [X] Next\n\n" +
                    "MEKANISME SANITY & MORALITY:\n" +
                    "  * Setiap pilihan dialog, menyelamatkan warga tak bersalah, atau membakar/menyuap\n" +
                    "    akan memengaruhi Moralitas dan Sanity Meter Anda.\n" +
                    "  * Jika Sanity menyentuh 0%, Julian akan mengalami kegilaan total (Ending 5).\n" +
                    "  * Nilai Sanity dan Moralitas menjadi syarat penentu untuk meraih Ending tertentu!\n"
                ));
                System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk kembali ke menu utama..."));
                scanner.nextLine();
            } else if (choice == optExit) {
                ConsoleFormatter.clearScreen();
                System.out.println(ConsoleFormatter.system("Sistem dimatikan. Sampai jumpa, Operator Mercer."));
                return;
            }
        }
    }
}
