package core;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import chapters.Chapter0Prologue;
import utils.ConsoleFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * That's Not My Neighbor-inspired Triage Terminal Layout:
 * - Top HUD: Title, Chapter, Patient Tabs, Sanity Meter, Morality Meter, Credits, Serum Quota
 * - Top-Left Corner: Character Portrait Frame
 * - Next to Character: Small Intercom Chat Box (Obrolan langsung)
 * - Center: Detail Informasi (Biometrics, Dossier, System Logs)
 * - Far Right: Action Menu navigable via Arrow Keys / WASD + Enter + Shortcuts
 */
public class ActionPanel {
    public static final String[] PORTRAIT_THORNE = {
        "      .--------------.      ",
        "     /   __________   \\     ",
        "    |   [ o ]--[ o ]   |    ",
        "    |        ||        |    ",
        "    |     .------.     |    ",
        "    |     | #### |     |    ",
        "     \\    '------'    /     ",
        "      '--------------'      ",
        "     /| [VESPERA PIN] |\\    ",
        "   _/ |  DIR. THORNE  | \\_  ",
        "  |___|_______________|___| "
    };

    public static final String[] PORTRAIT_VANE = {
        "      .==============.      ",
        "     /  [ GARNISUN ]  \\     ",
        "    |   ( O )  ( O )   |    ",
        "    |      ======      |    ",
        "    |    [--------]    |    ",
        "    |     ########     |    ",
        "     \\   '--------'   /     ",
        "      '=============='      ",
        "     /|   KOMANDAN    |\\    ",
        "   _/ |  GARRICK VANE | \\_  ",
        "  |___|_______________|___| "
    };

    public static final String[] PORTRAIT_ALICE = {
        "      .--------------.      ",
        "     /   ~~~~~~~~~~   \\     ",
        "    |   ( ^ )  ( ^ )   |    ",
        "    |        ..        |    ",
        "    |      \\____/      |    ",
        "    |     ( syal )     |    ",
        "     \\    '------'    /     ",
        "      '--------------'      ",
        "     /|  BURUNG KERTAS|\\    ",
        "   _/ |  ALICE MERCER | \\_  ",
        "  |___|_______________|___| "
    };

    public static class ActionItem {
        private String hotkey;
        private String label;
        private String commandFormat;
        private boolean requiresTarget;

        public ActionItem(String hotkey, String label, String commandFormat, boolean requiresTarget) {
            this.hotkey = hotkey;
            this.label = label;
            this.commandFormat = commandFormat;
            this.requiresTarget = requiresTarget;
        }

        public String getHotkey() {
            return hotkey;
        }

        public String getLabel() {
            return label;
        }

        public String getCommandFormat() {
            return commandFormat;
        }

        public boolean isRequiresTarget() {
            return requiresTarget;
        }
    }

    private int focusedPatientIndex;
    private int selectedActionIndex;
    private boolean talkMode;
    private int selectedTalkIndex;
    private NotesMenu notesMenu;

    public ActionPanel(Terminal terminal, GameState state) {
        this.focusedPatientIndex = 0;
        this.selectedActionIndex = 0;
        this.talkMode = false;
        this.selectedTalkIndex = 0;
        this.notesMenu = new NotesMenu(terminal, state);
    }

    public int getFocusedPatientIndex() {
        return focusedPatientIndex;
    }

    public void setFocusedPatientIndex(int focusedPatientIndex) {
        this.focusedPatientIndex = focusedPatientIndex;
    }

    public int getSelectedActionIndex() {
        return selectedActionIndex;
    }

    public void setSelectedActionIndex(int selectedActionIndex) {
        this.selectedActionIndex = selectedActionIndex;
    }

    public boolean isTalkMode() {
        return talkMode;
    }

    public void setTalkMode(boolean talkMode) {
        this.talkMode = talkMode;
    }

    public NotesMenu getNotesMenu() {
        return notesMenu;
    }

    public List<ActionItem> buildActionList(GameState state) {
        List<ActionItem> list = new ArrayList<>();
        Chapter ch = state.getCurrentChapter();
        int chNum = ch != null ? ch.getChapterNumber() : 0;

        list.add(new ActionItem("V", "Cek Biometrik (Vitals)", "SCAN_VITALS %s", true));
        list.add(new ActionItem("I", "Buka Berkas (Inspect)", "INSPECT %s", true));
        list.add(new ActionItem("O", "Obrol / Interkom (Talk)", "TALK_MODE", true));
        list.add(new ActionItem("E", "Suntik Serum (Approve)", "APPROVE %s", true));
        list.add(new ActionItem("L", "Bakar Plasma (LEMON)", "LEMON %s", true));

        if (chNum >= 4) {
            list.add(new ActionItem("T", "Transfer Blacksite (+8k)", "TRANSFER_BLACKSITE %s", true));
            list.add(new ActionItem("B", "Beli Stabilizer-X (12k)", "BUY_STABILIZER", false));
        }

        list.add(new ActionItem("K", "Cek Transmisi Garnisun", "CHECK_COMMS", false));
        list.add(new ActionItem("P", "Baca Surat Alice", "MSG_ALICE", false));
        list.add(new ActionItem("N", "Buka Catatan & Arsip", "NOTES_MENU", false));
        list.add(new ActionItem("G", "Simpan Game (Save)", "SAVE", false));

        if (state.isNewGamePlus()) {
            if (chNum == 3 && !state.getPlayer().isWarnedEvac()) {
                list.add(new ActionItem("Q", "[NG+] Evakuasi Alice", "WARN_EVAC C-14", false));
            }
            if (chNum == 5) {
                if (!state.getPlayer().isSynthesizedVaccine()) {
                    list.add(new ActionItem("Y", "[NG+] Duplikasi Vaksin", "SYNTHESIZE_VACCINE", false));
                }
                if (!state.getPlayer().isBroadcastedTruth()) {
                    list.add(new ActionItem("R", "[NG+] Siarkan Bukti", "BROADCAST_TRUTH", false));
                }
            }
        }

        list.add(new ActionItem("X", "Lanjut Bulan Berikutnya", "NEXT", false));
        return list;
    }

    /**
     * Reusable 4-Zone Story & Dialogue Renderer for Prologue, Chapter Briefings, and Interactive Story Events!
     * Lets the player navigate story choices using W/S (or Arrow keys) + Enter, or number keys 1..N.
     */
    public static int promptStoryChoice(
        Terminal terminal,
        Player player,
        String headerTitle,
        String speakerName,
        String statusBadge,
        String[] portrait,
        String speakerDialogue,
        String detailInfoText,
        List<String> choices
    ) {
        int selected = 0;
        ConsoleFormatter.animateTransition("MEMUAT DIALOG // " + speakerName);
        while (true) {
            ConsoleFormatter.clearScreen();

            // TOP HUD BAR (128 chars)
            ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);
            System.out.println(" " + ConsoleFormatter.phosphor("THE LEMON PROTOCOL") + " | "
                + ConsoleFormatter.system(headerTitle));

            int sanity = player.getSanity();
            int sBars = Math.max(0, Math.min(10, sanity / 10));
            String sanityBar = "[" + "=".repeat(sBars) + " ".repeat(10 - sBars) + "]";
            String sanityColor = sanity >= 70 ? ConsoleFormatter.BRIGHT_GREEN : (sanity >= 35 ? ConsoleFormatter.BRIGHT_YELLOW : ConsoleFormatter.BRIGHT_RED);

            int moral = player.getMorality();
            String moralColor = moral >= 15 ? ConsoleFormatter.BRIGHT_CYAN : (moral <= -15 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.WHITE);

            System.out.println(String.format(
                " OPERATOR: %s | SANITY: %s%s %d%% (%s)%s | MORAL: %s%+d (%s)%s | DANA: %s%d CR%s",
                player.getOperatorId(),
                sanityColor, sanityBar, sanity, player.getSanityLabel(), ConsoleFormatter.RESET,
                moralColor, moral, player.getMoralityLabel(), ConsoleFormatter.RESET,
                ConsoleFormatter.BRIGHT_YELLOW, player.getCredits(), ConsoleFormatter.RESET
            ));
            ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);

            List<String> leftMidLines = new ArrayList<>();
            List<String> chatWrapped = wrapTextStatic(speakerDialogue, 51);
            int chatRows = Math.max(13, chatWrapped.size());

            leftMidLines.add(ConsoleFormatter.system("+--[ KARAKTER ]----------------++--[ OBROLAN / TRANSMISI LANGSUNG ]--------------------+"));
            for (int r = 0; r < chatRows; r++) {
                String leftCell;
                if (r < portrait.length) {
                    leftCell = "|" + ConsoleFormatter.BRIGHT_CYAN + ConsoleFormatter.padRightVisible(portrait[r], 30) + ConsoleFormatter.RESET + "|";
                } else if (r == 11) {
                    leftCell = "|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" " + ConsoleFormatter.truncatePlain(speakerName, 29), 30)) + "|";
                } else if (r == 12) {
                    leftCell = "|" + ConsoleFormatter.warning(ConsoleFormatter.padRightVisible(" " + ConsoleFormatter.truncatePlain(statusBadge, 29), 30)) + "|";
                } else {
                    leftCell = "|" + " ".repeat(30) + "|";
                }

                String chatTxt = r < chatWrapped.size() ? chatWrapped.get(r) : "";
                String rightCell = "| " + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible(chatTxt, 52)) + " |";
                leftMidLines.add(leftCell + rightCell);
            }
            leftMidLines.add(ConsoleFormatter.system("+------------------------------++------------------------------------------------------+"));

            // CENTER DETAIL INFO (88 chars wide)
            leftMidLines.add(ConsoleFormatter.phosphor("+--[ DETAIL INFORMASI & SITUASI (TENGAH) ]---------------------------------------------+"));
            List<String> infoWrapped = new ArrayList<>();
            for (String para : detailInfoText.split("\n")) {
                if (para.trim().isEmpty()) {
                    infoWrapped.add("");
                } else {
                    infoWrapped.addAll(wrapTextStatic(para, 84));
                }
            }
            int infoRows = Math.max(4, infoWrapped.size());
            for (int i = 0; i < infoRows; i++) {
                String ln = i < infoWrapped.size() ? infoWrapped.get(i) : "";
                leftMidLines.add("| " + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible(ln, 84)) + " |");
            }
            leftMidLines.add(ConsoleFormatter.phosphor("+--------------------------------------------------------------------------------------+"));

            // RIGHT MENU (INTERACTIVE CHOICES, 38 chars wide)
            List<String> rightLines = new ArrayList<>();
            rightLines.add(ConsoleFormatter.phosphor("+--[ PILIHAN RESPON (WASD/ARROW) ]---+"));
            for (int i = 0; i < choices.size(); i++) {
                List<String> optWrap = wrapTextStatic(String.format("[%d] %s", i + 1, choices.get(i)), 32);
                for (int w = 0; w < optWrap.size(); w++) {
                    String prefix = (w == 0) ? (i == selected ? " > " : "   ") : "   ";
                    if (i == selected) {
                        rightLines.add("|" + ConsoleFormatter.color(ConsoleFormatter.padRightVisible(prefix + optWrap.get(w), 36), ConsoleFormatter.BRIGHT_GREEN) + "|");
                    } else {
                        rightLines.add("|" + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible(prefix + optWrap.get(w), 36)) + "|");
                    }
                }
            }
            while (rightLines.size() < leftMidLines.size() - 3) {
                rightLines.add("|" + " ".repeat(36) + "|");
            }
            rightLines.add(ConsoleFormatter.faint("+------------------------------------+"));
            rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" W/S / Panah : Pilih | Enter: OK", 36)) + "|");
            rightLines.add(ConsoleFormatter.phosphor("+------------------------------------+"));

            int totalRows = Math.max(leftMidLines.size(), rightLines.size());
            for (int r = 0; r < totalRows; r++) {
                String l = r < leftMidLines.size() ? leftMidLines.get(r) : " ".repeat(88);
                String rt = r < rightLines.size() ? rightLines.get(r) : "";
                System.out.println(" " + ConsoleFormatter.padRightVisible(l, 88) + " " + rt);
            }
            ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);
            if (!terminal.hasRawNav()) {
                System.out.print(ConsoleFormatter.phosphor(String.format(" [W/S + Enter] atau ketik [1-%d] > ", choices.size())));
            }

            String input = terminal.readNavKey();
            if (input == null) return selected + 1;
            String raw = input.trim();

            if (raw.isEmpty()) {
                return selected + 1;
            }
            if (NotesMenu.isUp(raw)) {
                selected = (selected - 1 + choices.size()) % choices.size();
                continue;
            }
            if (NotesMenu.isDown(raw)) {
                selected = (selected + 1) % choices.size();
                continue;
            }
            try {
                int num = Integer.parseInt(raw);
                if (num >= 1 && num <= choices.size()) {
                    return num;
                }
            } catch (NumberFormatException ignored) {}
        }
    }

    /**
     * Renders the 4-zone That's Not My Neighbor inspired triage interface (width = 114 chars):
     * Left+Middle (75 chars) | Right Menu (38 chars)
     */
    public void displayPanel(GameState state) {
        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) return;

        List<Patient> patients = currentChapter.getPatients();
        if (patients.isEmpty()) return;

        if (focusedPatientIndex >= patients.size()) {
            focusedPatientIndex = 0;
        }

        Patient target = patients.get(focusedPatientIndex);
        if (target.isProcessed() && !talkMode) {
            for (int i = 0; i < patients.size(); i++) {
                if (!patients.get(i).isProcessed()) {
                    focusedPatientIndex = i;
                    target = patients.get(i);
                    break;
                }
            }
        }

        Player player = state.getPlayer();

        // 1. TOP HUD BAR (128 chars)
        ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);
        String chTitle = currentChapter.getChapterNumber() == 0
            ? "PROLOG: SUMPAH DI BALIK KACA (Des 2052)"
            : String.format("CH %d: %s (%s)", currentChapter.getChapterNumber(), currentChapter.getTitle().toUpperCase(), currentChapter.getMonthYear());

        StringBuilder tabs = new StringBuilder();
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            String mark = switch (p.getStatus()) {
                case PENDING -> "?";
                case APPROVED -> "OK";
                case LEMONED -> "X";
                case TRANSFERRED -> "TR";
            };
            if (i == focusedPatientIndex) {
                tabs.append(ConsoleFormatter.color(String.format("<[%d]%s(%s)> ", i + 1, p.getIsolationChamber(), mark), ConsoleFormatter.BRIGHT_GREEN));
            } else {
                tabs.append(ConsoleFormatter.faint(String.format("[%d]%s(%s) ", i + 1, p.getIsolationChamber(), mark)));
            }
        }

        System.out.println(" " + ConsoleFormatter.phosphor("THE LEMON PROTOCOL") + " | "
            + ConsoleFormatter.system(chTitle) + " | BILIK: " + tabs.toString());

        int sanity = player.getSanity();
        int sBars = Math.max(0, Math.min(10, sanity / 10));
        String sanityBar = "[" + "=".repeat(sBars) + " ".repeat(10 - sBars) + "]";
        String sanityColor = sanity >= 70 ? ConsoleFormatter.BRIGHT_GREEN : (sanity >= 35 ? ConsoleFormatter.BRIGHT_YELLOW : ConsoleFormatter.BRIGHT_RED);

        int moral = player.getMorality();
        String moralColor = moral >= 15 ? ConsoleFormatter.BRIGHT_CYAN : (moral <= -15 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.WHITE);

        System.out.println(String.format(
            " SANITY: %s%s %d%% (%s)%s | MORAL: %s%+d (%s)%s | DANA: %s%d CR%s | SERUM: %s%02d%s",
            sanityColor, sanityBar, sanity, player.getSanityLabel(), ConsoleFormatter.RESET,
            moralColor, moral, player.getMoralityLabel(), ConsoleFormatter.RESET,
            ConsoleFormatter.BRIGHT_YELLOW, player.getCredits(), ConsoleFormatter.RESET,
            ConsoleFormatter.BRIGHT_GREEN, currentChapter.getRemainingSerumQuota(), ConsoleFormatter.RESET
        ));
        ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);

        List<String> leftMidLines = new ArrayList<>();

        // TOP SECTION: [KARAKTER (Kiri Pojok, 32)] + [KOTAK OBROLAN (Sebelahnya, 56)] = 88
        String[] portrait = target.getAsciiPortrait();
        List<String> chatLines = buildChatLines(target, 51);
        int chatRows = Math.max(13, chatLines.size());

        leftMidLines.add(ConsoleFormatter.system("+--[ KARAKTER ]----------------++--[ OBROLAN INTERKOM LANGSUNG ]-----------------------+"));
        for (int r = 0; r < chatRows; r++) {
            String leftCell;
            if (r < portrait.length) {
                String pCol = target.getLignificationPercentage() > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN;
                if (target.getStatus() == Patient.PatientStatus.LEMONED) pCol = ConsoleFormatter.RED;
                leftCell = "|" + pCol + ConsoleFormatter.padRightVisible(portrait[r], 30) + ConsoleFormatter.RESET + "|";
            } else if (r == 11) {
                leftCell = "|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" ID: " + target.getSubjectId() + " (" + target.getIsolationChamber() + ")", 30)) + "|";
            } else if (r == 12) {
                String stText = switch (target.getStatus()) {
                    case PENDING -> ConsoleFormatter.warning(" [MENUNGGU KEPUTUSAN]");
                    case APPROVED -> ConsoleFormatter.phosphor(" [TEROBATI SERUM]");
                    case LEMONED -> ConsoleFormatter.alert(" [DIMUSNAHKAN]");
                    case TRANSFERRED -> ConsoleFormatter.color(" [BLACKSITE]", ConsoleFormatter.YELLOW);
                };
                leftCell = "|" + ConsoleFormatter.padRightVisible(stText, 30) + "|";
            } else {
                leftCell = "|" + " ".repeat(30) + "|";
            }

            String chatTxt = r < chatLines.size() ? chatLines.get(r) : "";
            String chatCol = (r == 0) ? ConsoleFormatter.BRIGHT_YELLOW : ConsoleFormatter.WHITE;
            String rightCell = "| " + chatCol + ConsoleFormatter.padRightVisible(chatTxt, 52) + ConsoleFormatter.RESET + " |";
            leftMidLines.add(leftCell + rightCell);
        }
        leftMidLines.add(ConsoleFormatter.system("+------------------------------++------------------------------------------------------+"));

        // CENTER SECTION: [DETAIL INFORMASI & LOG SISTEM] (88 chars wide)
        leftMidLines.add(ConsoleFormatter.phosphor("+--[ DETAIL INFORMASI & REKAM MEDIS (TENGAH) ]-----------------------------------------+"));

        String ligStr = target.isVitalsScanned()
            ? String.format("%d%% (%s)", target.getLignificationPercentage(), target.getLignificationPercentage() > 45 ? "! >45% LEMON !" : "<=45% AMAN")
            : "[BELUM DIPINDAI - Pilih Cek Biometrik (V)]";
        String ligColor = !target.isVitalsScanned() ? ConsoleFormatter.GRAY
            : (target.getLignificationPercentage() > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN);

        String vitalsLine = target.isVitalsScanned()
            ? String.format("Suhu: %.1f C | Detak: %d bpm | Lignifikasi: %s%s%s", target.getTemperature(), target.getHeartRate(), ligColor, ligStr, ConsoleFormatter.RESET)
            : String.format("Suhu: --.- C | Detak: --- bpm | Lignifikasi: %s%s%s", ligColor, ligStr, ConsoleFormatter.RESET);

        leftMidLines.add("| " + ConsoleFormatter.padRightVisible(
            ConsoleFormatter.narrative(String.format("NAMA: %-26s | USIA: %d Th | PERAN: %s",
                ConsoleFormatter.truncatePlain(target.getName(), 26), target.getAge(), ConsoleFormatter.truncatePlain(target.getOccupation(), 24))), 84) + " |");
        leftMidLines.add("| " + ConsoleFormatter.padRightVisible(vitalsLine, 84) + " |");

        String historyText = target.isDossierInspected()
            ? target.getSocialHistory()
            : "[BERKAS TERTUTUP - Pilih 'Buka Berkas (I)' untuk membaca riwayat]";
        List<String> infoWrap = wrapTextStatic("BERKAS: " + historyText, 84);
        int berkasRows = Math.max(2, infoWrap.size());
        for (int i = 0; i < berkasRows; i++) {
            String ln = i < infoWrap.size() ? infoWrap.get(i) : "";
            String col = target.isDossierInspected() ? ConsoleFormatter.WHITE : ConsoleFormatter.GRAY;
            leftMidLines.add("| " + col + ConsoleFormatter.padRightVisible(ln, 84) + ConsoleFormatter.RESET + " |");
        }

        leftMidLines.add(ConsoleFormatter.faint("+--[ LOG SISTEM & AKTIVITAS TERBARU ]--------------------------------------------------+"));
        if (currentChapter instanceof Chapter0Prologue) {
            leftMidLines.add("| " + ConsoleFormatter.alert(ConsoleFormatter.padRightVisible("TUTORIAL: [V] Cek Biometrik -> [I] Buka Berkas -> [O] Obrol -> [E] Suntik", 84)) + " |");
            leftMidLines.add("| " + ConsoleFormatter.phosphor(ConsoleFormatter.padRightVisible("Lignifikasi Marcus Boyd 22% <= 45%. Lalu tekan [X] untuk lanjut Chapter 1!", 84)) + " |");
        } else {
            List<String> logs = state.getSystemLogs();
            int logCount = logs.size();
            for (int i = 0; i < 2; i++) {
                int idx = logCount - 2 + i;
                String logLine = (idx >= 0 && idx < logCount) ? "> " + ConsoleFormatter.truncatePlain(logs.get(idx), 81) : (i == 0 ? "> Terminal aktif. Menunggu tindakan Operator #04-K." : "");
                leftMidLines.add("| " + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(logLine, 84)) + " |");
            }
        }
        leftMidLines.add(ConsoleFormatter.phosphor("+--------------------------------------------------------------------------------------+"));

        // RIGHT SECTION: [MENU TINDAKAN] OR [MENU OBROLAN INTERKOM] (38 chars wide)
        List<String> rightLines = new ArrayList<>();
        if (talkMode) {
            List<String> talkOpts = Arrays.asList(
                "[1] Tanya kronologi paparan",
                "[2] Beri empati (+Moral/+Sanity)",
                "[3] Interogasi keras (-Moral)",
                "[0] Tutup saluran interkom"
            );
            rightLines.add(ConsoleFormatter.warning("+--[ MODE OBROLAN INTERKOM ]---------+"));
            for (int i = 0; i < talkOpts.size(); i++) {
                String txt = ConsoleFormatter.truncatePlain(talkOpts.get(i), 32);
                if (i == selectedTalkIndex) {
                    rightLines.add("|" + ConsoleFormatter.color(ConsoleFormatter.padRightVisible(" > " + txt, 36), ConsoleFormatter.BRIGHT_GREEN) + "|");
                } else {
                    rightLines.add("|" + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible("   " + txt, 36)) + "|");
                }
            }
            while (rightLines.size() < leftMidLines.size() - 3) {
                rightLines.add("|" + " ".repeat(36) + "|");
            }
            rightLines.add(ConsoleFormatter.faint("+------------------------------------+"));
            rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" W/S+Enter / [1-3]: Pilih Topik", 36)) + "|");
            rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" [0] / ESC : Kembali ke Menu", 36)) + "|");
            while (rightLines.size() < leftMidLines.size() - 1) {
                rightLines.add("|" + " ".repeat(36) + "|");
            }
            rightLines.add(ConsoleFormatter.warning("+------------------------------------+"));
        } else {
            List<ActionItem> actions = buildActionList(state);
            if (selectedActionIndex >= actions.size()) {
                selectedActionIndex = 0;
            }

            rightLines.add(ConsoleFormatter.phosphor("+--[ MENU TINDAKAN (WASD/ARROW) ]----+"));
            for (int i = 0; i < actions.size(); i++) {
                ActionItem act = actions.get(i);
                String lineText = String.format("[%s] %s", act.getHotkey(), ConsoleFormatter.truncatePlain(act.getLabel(), 28));
                if (i == selectedActionIndex) {
                    rightLines.add("|" + ConsoleFormatter.color(ConsoleFormatter.padRightVisible(" > " + lineText, 36), ConsoleFormatter.BRIGHT_GREEN) + "|");
                } else {
                    rightLines.add("|" + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible("   " + lineText, 36)) + "|");
                }
            }
            while (rightLines.size() < leftMidLines.size() - 3) {
                rightLines.add("|" + " ".repeat(36) + "|");
            }
            rightLines.add(ConsoleFormatter.faint("+------------------------------------+"));
            rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" W/S   : Naik/Turun | Enter: Pilih", 36)) + "|");
            rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" A/D   : Ganti Bilik Pasien", 36)) + "|");
            while (rightLines.size() < leftMidLines.size() - 1) {
                rightLines.add("|" + " ".repeat(36) + "|");
            }
            rightLines.add(ConsoleFormatter.phosphor("+------------------------------------+"));
        }

        // Render side-by-side!
        int totalRows = Math.max(leftMidLines.size(), rightLines.size());
        for (int r = 0; r < totalRows; r++) {
            String l = r < leftMidLines.size() ? leftMidLines.get(r) : " ".repeat(88);
            String rt = r < rightLines.size() ? rightLines.get(r) : "";
            System.out.println(" " + ConsoleFormatter.padRightVisible(l, 88) + " " + rt);
        }

        ConsoleFormatter.printDivider('=', 128, ConsoleFormatter.GREEN);
    }

    private List<String> buildChatLines(Patient p, int maxWidth) {
        List<String> lines = new ArrayList<>();
        List<String> history = p.getChatHistory();
        int start = Math.max(0, history.size() - 3);
        for (int i = start; i < history.size(); i++) {
            lines.addAll(wrapTextStatic(history.get(i), maxWidth));
        }
        if (lines.size() > 9) {
            return lines.subList(lines.size() - 9, lines.size());
        }
        return lines;
    }

    public static List<String> wrapTextStatic(String text, int maxLen) {
        List<String> lines = new ArrayList<>();
        if (text == null || text.isEmpty()) return lines;
        String[] words = text.split("\\s+");
        StringBuilder current = new StringBuilder();

        for (String w : words) {
            if (w.isEmpty()) continue;
            while (w.length() > maxLen) {
                if (current.length() > 0) {
                    lines.add(current.toString());
                    current = new StringBuilder();
                }
                lines.add(w.substring(0, maxLen));
                w = w.substring(maxLen);
            }
            if (current.length() > 0 && current.length() + w.length() + 1 > maxLen) {
                lines.add(current.toString());
                current = new StringBuilder();
            }
            if (current.length() > 0) current.append(" ");
            current.append(w);
        }
        if (current.length() > 0) {
            lines.add(current.toString());
        }
        return lines;
    }

    public String resolveCommand(GameState state, String input) {
        if (input == null) return null;
        String raw = input.trim();

        // Handle interactive Talk Mode right inside the 4-zone UI!
        if (talkMode) {
            Chapter ch = state.getCurrentChapter();
            Patient target = (ch != null && !ch.getPatients().isEmpty()) ? ch.getPatients().get(focusedPatientIndex) : null;
            if (raw.isEmpty()) {
                if (selectedTalkIndex == 3) {
                    talkMode = false;
                    return null;
                }
                if (target != null) {
                    return "MONITOR_CELL " + target.getSubjectId() + " " + (selectedTalkIndex + 1);
                }
                talkMode = false;
                return null;
            }
            if (NotesMenu.isUp(raw)) {
                selectedTalkIndex = (selectedTalkIndex - 1 + 4) % 4;
                return null;
            }
            if (NotesMenu.isDown(raw)) {
                selectedTalkIndex = (selectedTalkIndex + 1) % 4;
                return null;
            }
            if (raw.equals("0") || raw.equalsIgnoreCase("B") || raw.equalsIgnoreCase("ESC") || raw.equalsIgnoreCase("Q")) {
                talkMode = false;
                return null;
            }
            if ((raw.equals("1") || raw.equals("2") || raw.equals("3")) && target != null) {
                selectedTalkIndex = Integer.parseInt(raw) - 1;
                return "MONITOR_CELL " + target.getSubjectId() + " " + raw;
            }
            return null;
        }

        List<ActionItem> actions = buildActionList(state);

        // Empty input (Pressing Enter directly) executes the highlighted action
        if (raw.isEmpty()) {
            if (selectedActionIndex >= 0 && selectedActionIndex < actions.size()) {
                return executeActionItem(state, actions.get(selectedActionIndex));
            }
            return "";
        }

        String upper = raw.toUpperCase();

        // 1. WASD / Arrow Navigation
        if (NotesMenu.isUp(raw)) {
            selectedActionIndex = (selectedActionIndex - 1 + actions.size()) % actions.size();
            return null;
        }
        if (NotesMenu.isDown(raw)) {
            selectedActionIndex = (selectedActionIndex + 1) % actions.size();
            return null;
        }
        if (NotesMenu.isLeft(raw) || upper.equals("A") || upper.equals("PREV") || upper.equals("P1")) {
            if (upper.equals("P1")) focusedPatientIndex = 0;
            else switchPatientPrev(state);
            return null;
        }
        if (NotesMenu.isRight(raw) || upper.equals("D") || upper.equals("TAB") || upper.equals("\t") || upper.equals("NEXT_PATIENT") || upper.equals("P2")) {
            if (upper.equals("P2")) {
                Chapter ch = state.getCurrentChapter();
                if (ch != null && ch.getPatients().size() > 1) focusedPatientIndex = 1;
            } else {
                switchPatientNext(state);
            }
            return null;
        }

        // 2. Direct Notes Menu
        if (upper.equals("N") || upper.equals("C") || upper.equals("CATATAN") || upper.equals("NOTES")) {
            notesMenu.openMenu();
            return null;
        }

        // 3. Match Action Hotkeys (V, I, O, E, L, T, B, K, P, G, Q, Y, R, X)
        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            if (upper.equals(act.getHotkey())) {
                selectedActionIndex = i;
                return executeActionItem(state, act);
            }
        }

        // 4. Direct typed command fallback
        return raw;
    }

    private String executeActionItem(GameState state, ActionItem act) {
        if (act.getCommandFormat().equals("NOTES_MENU")) {
            notesMenu.openMenu();
            return null;
        }

        if (act.getCommandFormat().equals("TALK_MODE")) {
            Chapter ch = state.getCurrentChapter();
            if (ch != null && !ch.getPatients().isEmpty()) {
                Patient target = ch.getPatients().get(focusedPatientIndex);
                if (target.getStatus() == Patient.PatientStatus.LEMONED || target.getStatus() == Patient.PatientStatus.TRANSFERRED) {
                    state.log("Interkom " + target.getIsolationChamber() + " mati (bilik kosong).");
                    return null;
                }
                this.talkMode = true;
                this.selectedTalkIndex = 0;
            }
            return null;
        }

        if (act.isRequiresTarget()) {
            Chapter ch = state.getCurrentChapter();
            if (ch != null && !ch.getPatients().isEmpty()) {
                if (focusedPatientIndex >= ch.getPatients().size()) {
                    focusedPatientIndex = 0;
                }
                Patient target = ch.getPatients().get(focusedPatientIndex);
                return String.format(act.getCommandFormat(), target.getSubjectId());
            }
        }

        return act.getCommandFormat();
    }

    public void switchPatientNext(GameState state) {
        Chapter ch = state.getCurrentChapter();
        if (ch != null && !ch.getPatients().isEmpty()) {
            focusedPatientIndex = (focusedPatientIndex + 1) % ch.getPatients().size();
        }
    }

    public void switchPatientPrev(GameState state) {
        Chapter ch = state.getCurrentChapter();
        if (ch != null && !ch.getPatients().isEmpty()) {
            focusedPatientIndex = (focusedPatientIndex - 1 + ch.getPatients().size()) % ch.getPatients().size();
        }
    }
}
