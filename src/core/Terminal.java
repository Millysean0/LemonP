package core;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import endings.Ending;
import utils.ConsoleFormatter;
import utils.KeyReader;
import java.util.List;
import java.util.Scanner;

/**
 * Handles console display rendering, user inputs, and visual presentation
 * of The Lemon Protocol CRT interface.
 */
public class Terminal {
    private Scanner scanner;

    public Terminal() {
        this.scanner = new Scanner(System.in);
    }

    public Terminal(Scanner scanner) {
        this.scanner = scanner;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void displayBootSequence(Player player, boolean isNgPlus) {
        System.out.println(ConsoleFormatter.phosphor(ConsoleFormatter.getBootBanner()));
        System.out.println(ConsoleFormatter.system("[BOOTING SECURE FIRMWARE v2.0.53]..."));
        System.out.println(ConsoleFormatter.narrative("AUTHENTICATING BIOMETRIC IMPRINT... "));
        System.out.println(ConsoleFormatter.system(String.format("OPERATOR VERIFIED: %s (%s)", player.getOperatorId(), player.getName())));
        System.out.println(ConsoleFormatter.phosphor("INCINERATOR SYSTEM: READY [1,200 C PLASMA CHAMBER]"));
        System.out.println(ConsoleFormatter.phosphor("PNEUMATIC INJECTOR: CALIBRATED"));
        if (isNgPlus) {
            System.out.println(ConsoleFormatter.alert(">>> MEMORI TEMPORAL SIKLUS SEBELUMNYA TERHUBUNG (NEW GAME+) <<<"));
        }
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
        System.out.println();
    }

    public void displayChapterIntro(Chapter chapter, Player player) {
        ConsoleFormatter.printHeader(String.format("CHAPTER %d: %s (%s)",
            chapter.getChapterNumber(), chapter.getTitle().toUpperCase(), chapter.getMonthYear()));
        
        System.out.println(ConsoleFormatter.narrative(">> SITUASI DUNIA:"));
        System.out.println(ConsoleFormatter.narrative(chapter.getWorldStateIntro()));
        System.out.println();

        System.out.println(ConsoleFormatter.alert(">> INCOMING MEMORANDUM // DIREKTUR MARCUS THORNE:"));
        System.out.println(ConsoleFormatter.color("\"" + chapter.getDirectorMessage() + "\"", ConsoleFormatter.WHITE));
        System.out.println();

        System.out.println(ConsoleFormatter.phosphor(String.format(
            "[STATUS TRIAGE]: KUOTA XYLO-SERUM TERSEDIA: %02d DOSIS | GAJI OPERATOR MASUK: +1.200 CR",
            chapter.getRemainingSerumQuota()
        )));
        ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.GREEN);
    }

    public void displayPatientQueue(List<Patient> patients) {
        System.out.println(ConsoleFormatter.system(String.format("\n[ANTREAN BILIK ISOLASI: %d SUBJEK MENUNGGU KEPUTUSAN]", patients.size())));
        for (Patient p : patients) {
            String statusMarker = switch (p.getStatus()) {
                case PENDING -> ConsoleFormatter.warning("[MENUNGGU]");
                case APPROVED -> ConsoleFormatter.phosphor("[TEROBATI]");
                case LEMONED -> ConsoleFormatter.alert("[DIMUSNAHKAN]");
                case TRANSFERRED -> ConsoleFormatter.color("[DITRANSFER]", ConsoleFormatter.YELLOW);
            };
            System.out.println(String.format("  * %-7s | %-24s | Usia: %2d | Bilik: %-8s | %s",
                p.getSubjectId(), p.getName(), p.getAge(), p.getIsolationChamber(), statusMarker));
        }
        System.out.println(ConsoleFormatter.faint("Ketik 'INSPECT [#ID]' atau 'SCAN_VITALS [#ID]' untuk analisis. Ketik 'HELP' untuk panduan."));
        ConsoleFormatter.printDivider('.', 72, ConsoleFormatter.GRAY);
    }

    public void displayPrompt(Player player, Chapter chapter) {
        String quotaInfo = chapter != null ? "SERUM: " + chapter.getRemainingSerumQuota() : "";
        System.out.print(String.format(
            "\n%s[#04-K | SANITY: %d%% | DANA: %d CR | %s]%s\n> ",
            ConsoleFormatter.BRIGHT_GREEN,
            player.getSanity(),
            player.getCredits(),
            quotaInfo,
            ConsoleFormatter.RESET
        ));
    }

    public String readInput() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    public boolean hasRawNav() {
        return KeyReader.isInteractiveConsole() && System.getProperty("os.name").toLowerCase().contains("win");
    }

    /**
     * Reads a single keystroke immediately in interactive Windows console mode (no Enter needed),
     * or falls back to Scanner.nextLine() in piped/non-interactive environments.
     */
    public String readNavKey() {
        String key = KeyReader.readSingleKey();
        if (key != null) {
            return key;
        }
        return readInput();
    }

    public void displayEnding(Ending ending, Player player) {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printDivider('#', 72, ConsoleFormatter.BRIGHT_RED);
        System.out.println(ConsoleFormatter.color(String.format("          === ENDING %d: %s ===",
            ending.getType().getId(), ending.getType().getTitle().toUpperCase()), ConsoleFormatter.BRIGHT_YELLOW));
        System.out.println(ConsoleFormatter.color("                  " + ending.getType().getSubtitle(), ConsoleFormatter.WHITE));
        ConsoleFormatter.printDivider('#', 72, ConsoleFormatter.BRIGHT_RED);
        System.out.println();

        for (String paragraph : ending.getNarrativeEpilogue().split("\n")) {
            System.out.println(ConsoleFormatter.narrative("  " + paragraph));
        }
        System.out.println();
        ConsoleFormatter.printDivider('~', 72, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.color("  MAKNA FILOSOFIS & KONSEKUENSI MORAL:", ConsoleFormatter.CYAN));
        System.out.println(ConsoleFormatter.narrative("  " + ending.getPhilosophicalMeaning()));
        ConsoleFormatter.printDivider('~', 72, ConsoleFormatter.CYAN);
        System.out.println();

        System.out.println(ConsoleFormatter.system("  [REKAPITULASI PROFIL AKHIR OPERATOR]:"));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Total Pasien Diselamatkan (APPROVE) : %d", player.getApprovesDone())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Total Pasien Dimusnahkan (LEMON)    : %d", player.getLemonsExecuted())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Total Suap Diterima                : %d kali", player.getBribesAccepted())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Pasien Dijual ke Sindikat          : %d subjek", player.getTransfersDone())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Sisa Kewarasan Akhir (Sanity)      : %d%% (%s)", player.getSanity(), player.getSanityLabel())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Skor Moralitas Akhir (Morality)     : %+d (%s)", player.getMorality(), player.getMoralityLabel())));
        System.out.println(ConsoleFormatter.narrative(String.format("   * Saldo Kredit Terkumpul             : %d CR", player.getCredits())));
        ConsoleFormatter.printDivider('#', 72, ConsoleFormatter.BRIGHT_RED);
    }
}
