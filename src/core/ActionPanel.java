package core;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import chapters.Chapter0Prologue;
import utils.ConsoleFormatter;
import java.util.ArrayList;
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
    private NotesMenu notesMenu;

    public ActionPanel(Terminal terminal, GameState state) {
        this.focusedPatientIndex = 0;
        this.selectedActionIndex = 0;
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

    public NotesMenu getNotesMenu() {
        return notesMenu;
    }

    public List<ActionItem> buildActionList(GameState state) {
        List<ActionItem> list = new ArrayList<>();
        Chapter ch = state.getCurrentChapter();
        int chNum = ch != null ? ch.getChapterNumber() : 0;

        list.add(new ActionItem("V", "Cek Biometrik (Vitals)", "SCAN_VITALS %s", true));
        list.add(new ActionItem("I", "Buka Berkas (Inspect)", "INSPECT %s", true));
        list.add(new ActionItem("O", "Obrol / Interkom (Talk)", "MONITOR_CELL %s", true));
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
     * Renders the 4-zone That's Not My Neighbor inspired console interface (width = 114 chars):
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
        if (target.isProcessed()) {
            for (int i = 0; i < patients.size(); i++) {
                if (!patients.get(i).isProcessed()) {
                    focusedPatientIndex = i;
                    target = patients.get(i);
                    break;
                }
            }
        }

        Player player = state.getPlayer();

        // 1. TOP HUD BAR (114 chars)
        ConsoleFormatter.printDivider('=', 114, ConsoleFormatter.GREEN);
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

        // Sanity Meter & Morality Meter Bar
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
        ConsoleFormatter.printDivider('=', 114, ConsoleFormatter.GREEN);

        // Build Left+Middle Rows (75 chars wide) and Right Menu Rows (37 chars wide)
        // Left-Corner Character Frame (23 chars) + Chat Box next to it (51 chars) = 75 chars
        List<String> leftMidLines = new ArrayList<>();

        // TOP SECTION: [KARAKTER (Kiri Pojok)] + [KOTAK OBROLAN (Sebelahnya)]
        String[] portrait = target.getAsciiPortrait();
        List<String> chatLines = buildChatLines(target, 47);

        leftMidLines.add(ConsoleFormatter.system("+--[ KARAKTER ]-------++--[ OBROLAN INTERKOM LANGSUNG ]--------------------+"));
        for (int r = 0; r < 9; r++) {
            String leftCell;
            if (r < portrait.length) {
                String pCol = target.getLignificationPercentage() > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN;
                if (target.getStatus() == Patient.PatientStatus.LEMONED) pCol = ConsoleFormatter.RED;
                leftCell = "|" + pCol + ConsoleFormatter.padRightVisible(portrait[r], 20) + ConsoleFormatter.RESET + "|";
            } else if (r == 7) {
                leftCell = "|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" ID: " + target.getSubjectId() + " (" + target.getIsolationChamber() + ")", 20)) + "|";
            } else {
                String stText = switch (target.getStatus()) {
                    case PENDING -> ConsoleFormatter.warning(" [MENUNGGU KEPUTUSAN]");
                    case APPROVED -> ConsoleFormatter.phosphor(" [TEROBATI SERUM]");
                    case LEMONED -> ConsoleFormatter.alert(" [DIMUSNAHKAN]");
                    case TRANSFERRED -> ConsoleFormatter.color(" [BLACKSITE]", ConsoleFormatter.YELLOW);
                };
                leftCell = "|" + ConsoleFormatter.padRightVisible(stText, 20) + "|";
            }

            String chatTxt = r < chatLines.size() ? chatLines.get(r) : "";
            String chatCol = r == 0 ? ConsoleFormatter.BRIGHT_YELLOW : ConsoleFormatter.WHITE;
            String rightCell = "| " + chatCol + ConsoleFormatter.padRightVisible(chatTxt, 49) + ConsoleFormatter.RESET + "|";
            leftMidLines.add(leftCell + rightCell);
        }
        leftMidLines.add(ConsoleFormatter.system("+---------------------++---------------------------------------------------+"));

        // CENTER SECTION: [DETAIL INFORMASI & LOG SISTEM] (75 chars wide)
        leftMidLines.add(ConsoleFormatter.phosphor("+--[ DETAIL INFORMASI & REKAM MEDIS (TENGAH) ]-----------------------------+"));

        String ligStr = target.isVitalsScanned()
            ? String.format("%d%% (%s)", target.getLignificationPercentage(), target.getLignificationPercentage() > 45 ? "! >45% LEMON !" : "<=45% AMAN")
            : "[BELUM DIPINDAI - PILIH CEK BIOMETRIK]";
        String ligColor = !target.isVitalsScanned() ? ConsoleFormatter.GRAY
            : (target.getLignificationPercentage() > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN);

        String vitalsLine = target.isVitalsScanned()
            ? String.format(" Suhu: %.1f C | Detak: %d bpm | Lignifikasi: %s%s%s", target.getTemperature(), target.getHeartRate(), ligColor, ligStr, ConsoleFormatter.RESET)
            : String.format(" Suhu: --.- C | Detak: --- bpm | Lignifikasi: %s%s%s", ligColor, ligStr, ConsoleFormatter.RESET);

        leftMidLines.add("|" + ConsoleFormatter.padRightVisible(
            ConsoleFormatter.narrative(String.format(" NAMA: %-24s | USIA: %d Th | PERAN: %s",
                ConsoleFormatter.truncatePlain(target.getName(), 24), target.getAge(), ConsoleFormatter.truncatePlain(target.getOccupation(), 20))), 74) + "|");
        leftMidLines.add("|" + ConsoleFormatter.padRightVisible(vitalsLine, 74) + "|");

        String historyText = target.isDossierInspected()
            ? target.getSocialHistory()
            : "[BERKAS TERTUTUP - Pilih 'Buka Berkas (Inspect)' untuk membaca riwayat]";
        List<String> infoWrap = wrapText("BERKAS: " + historyText, 71);
        for (int i = 0; i < 2; i++) {
            String ln = i < infoWrap.size() ? infoWrap.get(i) : "";
            String col = target.isDossierInspected() ? ConsoleFormatter.WHITE : ConsoleFormatter.GRAY;
            leftMidLines.add("| " + col + ConsoleFormatter.padRightVisible(ln, 73) + ConsoleFormatter.RESET + "|");
        }

        // Tutorial hint or System Log inside center box
        leftMidLines.add(ConsoleFormatter.faint("+--[ LOG SISTEM & AKTIVITAS TERBARU ]--------------------------------------+"));
        if (currentChapter instanceof Chapter0Prologue) {
            leftMidLines.add("| " + ConsoleFormatter.alert(ConsoleFormatter.padRightVisible("TUTORIAL: [V] Cek Biometrik -> [I] Buka Berkas -> [O] Obrol -> [E] Suntik", 73)) + "|");
            leftMidLines.add("| " + ConsoleFormatter.phosphor(ConsoleFormatter.padRightVisible("Lignifikasi Marcus Boyd 22% <= 45%. Lalu tekan [X] untuk lanjut Chapter 1!", 73)) + "|");
        } else {
            List<String> logs = state.getSystemLogs();
            int logCount = logs.size();
            for (int i = 0; i < 2; i++) {
                int idx = logCount - 2 + i;
                String logLine = (idx >= 0 && idx < logCount) ? "> " + ConsoleFormatter.truncatePlain(logs.get(idx), 70) : (i == 0 ? "> Terminal aktif. Menunggu tindakan Operator #04-K." : "");
                leftMidLines.add("| " + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(logLine, 73)) + "|");
            }
        }
        leftMidLines.add(ConsoleFormatter.phosphor("+--------------------------------------------------------------------------+"));

        // RIGHT SECTION: [MENU TINDAKAN] (37 chars wide)
        List<ActionItem> actions = buildActionList(state);
        if (selectedActionIndex >= actions.size()) {
            selectedActionIndex = 0;
        }

        List<String> rightLines = new ArrayList<>();
        rightLines.add(ConsoleFormatter.phosphor("+--[ MENU TINDAKAN (WASD/ARROW) ]---+"));
        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            String lineText = String.format("[%s] %s", act.getHotkey(), ConsoleFormatter.truncatePlain(act.getLabel(), 27));
            if (i == selectedActionIndex) {
                rightLines.add("|" + ConsoleFormatter.color(ConsoleFormatter.padRightVisible(" > " + lineText, 35), ConsoleFormatter.BRIGHT_GREEN) + "|");
            } else {
                rightLines.add("|" + ConsoleFormatter.narrative(ConsoleFormatter.padRightVisible("   " + lineText, 35)) + "|");
            }
        }
        while (rightLines.size() < leftMidLines.size() - 3) {
            rightLines.add("|" + " ".repeat(35) + "|");
        }
        rightLines.add(ConsoleFormatter.faint("+-----------------------------------+"));
        rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" W/S   : Naik/Turun | Enter: Pilih", 35)) + "|");
        rightLines.add("|" + ConsoleFormatter.system(ConsoleFormatter.padRightVisible(" A/D   : Ganti Bilik Pasien", 35)) + "|");
        while (rightLines.size() < leftMidLines.size() - 1) {
            rightLines.add("|" + " ".repeat(35) + "|");
        }
        rightLines.add(ConsoleFormatter.phosphor("+-----------------------------------+"));

        // Render side-by-side!
        int totalRows = Math.max(leftMidLines.size(), rightLines.size());
        for (int r = 0; r < totalRows; r++) {
            String l = r < leftMidLines.size() ? leftMidLines.get(r) : " ".repeat(76);
            String rt = r < rightLines.size() ? rightLines.get(r) : "";
            System.out.println(" " + ConsoleFormatter.padRightVisible(l, 76) + " " + rt);
        }

        ConsoleFormatter.printDivider('=', 114, ConsoleFormatter.GREEN);
    }

    private List<String> buildChatLines(Patient p, int maxWidth) {
        List<String> lines = new ArrayList<>();
        List<String> history = p.getChatHistory();
        int start = Math.max(0, history.size() - 3);
        for (int i = start; i < history.size(); i++) {
            lines.addAll(wrapText(history.get(i), maxWidth));
        }
        if (lines.size() > 9) {
            return lines.subList(lines.size() - 9, lines.size());
        }
        return lines;
    }

    private List<String> wrapText(String text, int maxLen) {
        List<String> lines = new ArrayList<>();
        if (text == null) return lines;
        String[] words = text.split("\\s+");
        StringBuilder current = new StringBuilder();

        for (String w : words) {
            if (current.length() + w.length() + 1 > maxLen) {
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
        List<ActionItem> actions = buildActionList(state);

        // Empty input (Pressing Enter directly) executes the highlighted action
        if (raw.isEmpty()) {
            if (selectedActionIndex >= 0 && selectedActionIndex < actions.size()) {
                return executeActionItem(state, actions.get(selectedActionIndex));
            }
            return "";
        }

        String upper = raw.toUpperCase();

        // 1. WASD / Arrow Navigation (Zero conflicts with action hotkeys!)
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

        // 4. Direct typed command fallback (e.g., APPROVE #0105, SCAN_VITALS #0104, EXIT)
        return raw;
    }

    private String executeActionItem(GameState state, ActionItem act) {
        if (act.getCommandFormat().equals("NOTES_MENU")) {
            notesMenu.openMenu();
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
