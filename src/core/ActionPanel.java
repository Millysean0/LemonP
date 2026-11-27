package core;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import chapters.Chapter0Prologue;
import utils.ConsoleFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Visual Novel-style Action Panel and Story Stage.
 * Focuses screen space on narrative dialogues, biometrics, and emotional transcripts,
 * while providing an intuitive action dock with keyboard shortcuts at the bottom.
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

        list.add(new ActionItem("V", "Periksa Biometrik (Check Vitals)", "SCAN_VITALS %s", true));
        list.add(new ActionItem("I", "Buka Berkas Riwayat (Inspect Dossier)", "INSPECT %s", true));
        list.add(new ActionItem("O", "Obrol / Audio Interkom (Monitor Cell)", "MONITOR_CELL %s", true));
        list.add(new ActionItem("A", "Suntik 1 Dosis Xylo-Serum (Approve)", "APPROVE %s", true));
        list.add(new ActionItem("L", "Musnahkan dgn Insinerator 1.200 C (LEMON)", "LEMON %s", true));

        if (chNum >= 4) {
            list.add(new ActionItem("T", "Transfer Sindikat Blacksite (+8.000 CR)", "TRANSFER_BLACKSITE %s", true));
            list.add(new ActionItem("B", "Beli Stabilizer-X Pasar Gelap (12.000 CR)", "BUY_STABILIZER", false));
        }

        list.add(new ActionItem("K", "Cek Transmisi Garnisun & Komunikasi", "CHECK_COMMS", false));
        list.add(new ActionItem("P", "Buka Terminal Pesan Alice", "MSG_ALICE", false));
        list.add(new ActionItem("N", "Buka Menu Catatan & Arsip Dokumen", "NOTES_MENU", false));
        list.add(new ActionItem("S", "Simpan Permainan (Save Game)", "SAVE", false));

        // NG+ Special Actions
        if (state.isNewGamePlus()) {
            if (chNum == 3 && !state.getPlayer().isWarnedEvac()) {
                list.add(new ActionItem("W", "[NG+] Peringatkan Alice di Blok C-14", "WARN_EVAC C-14", false));
            }
            if (chNum == 5) {
                if (!state.getPlayer().isSynthesizedVaccine()) {
                    list.add(new ActionItem("Y", "[NG+] Duplikasi Serum Vaksin (Synthesize)", "SYNTHESIZE_VACCINE", false));
                }
                if (!state.getPlayer().isBroadcastedTruth()) {
                    list.add(new ActionItem("R", "[NG+] Siarkan Bukti Korupsi Thorne (Broadcast)", "BROADCAST_TRUTH", false));
                }
            }
        }

        list.add(new ActionItem("X", "Selesaikan Triase & Lanjut Bulan Berikutnya", "NEXT", false));
        return list;
    }

    /**
     * Renders an authentic Visual Novel interface:
     * 1. Top Status HUD Bar
     * 2. Middle Story & Dialogue Stage (Focus of Screen)
     * 3. Bottom Action Dock & Shortcut Buttons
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

        // 1. TOP STATUS HUD BAR
        ConsoleFormatter.printDivider('=', 78, ConsoleFormatter.GREEN);
        String chTitle = currentChapter.getChapterNumber() == 0 
            ? "PROLOG: UJIAN SUMPAH TRIASE (DESEMBER 2052)" 
            : String.format("CHAPTER %d: %s (%s)", currentChapter.getChapterNumber(), currentChapter.getTitle().toUpperCase(), currentChapter.getMonthYear());
        
        System.out.println(ConsoleFormatter.phosphor(String.format(
            " VESPERA-BIOTECH // SEKTOR 04 TRIASE | %s", chTitle
        )));

        int sanityLevel = player.getSanity();
        int bars = Math.max(0, Math.min(10, sanityLevel / 10));
        StringBuilder sanityBar = new StringBuilder("[");
        for (int b = 0; b < 10; b++) {
            sanityBar.append(b < bars ? "=" : " ");
        }
        sanityBar.append("]");

        String sanityColor = sanityLevel > 60 ? ConsoleFormatter.BRIGHT_GREEN : (sanityLevel > 30 ? ConsoleFormatter.BRIGHT_YELLOW : ConsoleFormatter.BRIGHT_RED);
        System.out.println(String.format(
            " OPERATOR: %s (%s) | SANITY: %s%s %d%%%s | DANA: %s%d CR%s | KUOTA SERUM: %s%02d DOSIS%s",
            player.getOperatorId(), player.getName(),
            sanityColor, sanityBar.toString(), sanityLevel, ConsoleFormatter.RESET,
            ConsoleFormatter.BRIGHT_YELLOW, player.getCredits(), ConsoleFormatter.RESET,
            ConsoleFormatter.BRIGHT_GREEN, currentChapter.getRemainingSerumQuota(), ConsoleFormatter.RESET
        ));
        ConsoleFormatter.printDivider('=', 78, ConsoleFormatter.GREEN);

        // 2. MIDDLE STORY & DIALOGUE STAGE (VISUAL NOVEL FOCUS)
        System.out.println(ConsoleFormatter.system(String.format(
            " +------------------ [ BILIK %-14s // SUBJEK: %-6s ] ------------------+",
            target.getIsolationChamber().toUpperCase(), target.getSubjectId()
        )));

        String statusBadge = switch (target.getStatus()) {
            case PENDING -> ConsoleFormatter.warning("[STATUS: MENUNGGU EVALUASI MEDIS]");
            case APPROVED -> ConsoleFormatter.phosphor("[STATUS: TELAH DISUNTIK XYLO-SERUM]");
            case LEMONED -> ConsoleFormatter.alert("[STATUS: TELAH DIMUSNAHKAN PLASMA 1.200 C]");
            case TRANSFERRED -> ConsoleFormatter.color("[STATUS: TELAH DITRANSFER KE SINDIKAT]", ConsoleFormatter.YELLOW);
        };

        System.out.println(String.format(
            " | NAMA LENGKAP : %-32s | %s",
            target.getName(), statusBadge
        ));
        System.out.println(String.format(
            " | USIA / PERAN : %d Tahun / %-46s |",
            target.getAge(), target.getOccupation()
        ));

        int lig = target.getLignificationPercentage();
        String ligColor = lig > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN;
        String warningLabel = lig > 45 ? "! MELEBIHI AMBANG 45% !" : "RESPONSIF TERHADAP SERUM";
        System.out.println(String.format(
            " | BIOMETRIK    : Suhu: %.1f C | Detak: %3d bpm | Lignifikasi: %s%2d%% (%s)%s |",
            target.getTemperature(), target.getHeartRate(),
            ligColor, lig, warningLabel, ConsoleFormatter.RESET
        ));

        System.out.println(ConsoleFormatter.system(" +----------------------------------------------------------------------------+"));
        System.out.println(ConsoleFormatter.system(" | TRANSKRIP INTERKOM BILIK ISOLASI:                                          |"));
        System.out.println(ConsoleFormatter.color(String.format(" | [ %s ]", target.getName().toUpperCase()), ConsoleFormatter.BRIGHT_YELLOW));

        // Format dialog wrap in box
        String dialog = target.getDialogueAudio();
        List<String> wrappedLines = wrapText(dialog, 72);
        for (String line : wrappedLines) {
            System.out.println(ConsoleFormatter.narrative(String.format(" |   \"%s\"", line)));
        }
        System.out.println(ConsoleFormatter.system(" +----------------------------------------------------------------------------+"));

        // If in Prologue Chapter, display interactive tutorial guidance!
        if (currentChapter instanceof Chapter0Prologue) {
            System.out.println(ConsoleFormatter.alert(" [TUTORIAL SUMPAH TRIASE]:"));
            System.out.println(ConsoleFormatter.narrative("  1. Tekan [V] cek biometrik | 2. Tekan [I] cek berkas | 3. Tekan [O] dengar audio | [N] catatan"));
            System.out.println(ConsoleFormatter.phosphor("  4. Karena lignifikasi Marcus Boyd (22%) <= 45%, tekan [A] untuk menyuntikkan serum!"));
            System.out.println(ConsoleFormatter.faint("  5. Tekan [S] untuk simpan game. Setelah terobati, tekan [X] untuk lanjut ke Januari 2053."));
            ConsoleFormatter.printDivider('-', 78, ConsoleFormatter.CYAN);
        }

        // 3. TARGET PATIENT SELECTOR TABS
        StringBuilder tabs = new StringBuilder(" BILIK TARGET: ");
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            String pStatus = switch (p.getStatus()) {
                case PENDING -> "MENUNGGU";
                case APPROVED -> "OK";
                case LEMONED -> "PURGED";
                case TRANSFERRED -> "TRANSFERRED";
            };

            if (i == focusedPatientIndex) {
                tabs.append(ConsoleFormatter.color(String.format(" < [%d] %s: %s (%s) > ",
                    i + 1, p.getIsolationChamber(), p.getName(), pStatus), ConsoleFormatter.BRIGHT_GREEN));
            } else {
                tabs.append(ConsoleFormatter.faint(String.format("   [%d] %s: %s   ",
                    i + 1, p.getIsolationChamber(), p.getName())));
            }
        }
        System.out.println(tabs.toString());
        ConsoleFormatter.printDivider('-', 78, ConsoleFormatter.GREEN);

        // 4. BOTTOM ACTION DOCK & SHORTCUT BAR
        List<ActionItem> actions = buildActionList(state);
        if (selectedActionIndex >= actions.size()) {
            selectedActionIndex = 0;
        }

        System.out.println(ConsoleFormatter.phosphor(" PANEL TINDAKAN CEPAT:"));

        // Render in clean organized view
        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            String hotkeyBadge = "[" + act.getHotkey() + "]";
            if (i == selectedActionIndex) {
                System.out.println(ConsoleFormatter.color(String.format(
                    "   > %-4s %-54s <", hotkeyBadge, act.getLabel()
                ), ConsoleFormatter.BRIGHT_GREEN));
            } else {
                System.out.println(String.format(
                    "     %-4s %-54s", ConsoleFormatter.system(hotkeyBadge), ConsoleFormatter.narrative(act.getLabel())
                ));
            }
        }

        ConsoleFormatter.printDivider('-', 78, ConsoleFormatter.GRAY);
        System.out.println(ConsoleFormatter.faint(
            " KONTROL: [W/S] Sorot Tindakan | [Enter] Eksekusi | [Tab / < / >] Ganti Bilik | [V/I/O/A/L/N/S/X] Shortcut"
        ));
        ConsoleFormatter.printDivider('=', 78, ConsoleFormatter.GREEN);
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

        // 1. Direct Notes Menu
        if (upper.equals("N") || upper.equals("C") || upper.equals("CATATAN") || upper.equals("NOTES")) {
            notesMenu.openMenu();
            return null;
        }

        // 2. Direct Switch Patient Tabs
        if (upper.equals("<") || upper.equals(",") || upper.equals("[") || upper.equals("PREV") || upper.equals("P1") || upper.equals("B1") || upper.equals("BILIK 1")) {
            if (upper.equals("P1") || upper.equals("B1") || upper.equals("BILIK 1")) {
                focusedPatientIndex = 0;
            } else {
                switchPatientPrev(state);
            }
            return null;
        }
        if (upper.equals(">") || upper.equals(".") || upper.equals("]") || upper.equals("TAB") || upper.equals("\t") || upper.equals("NEXT_PATIENT") || upper.equals("P2") || upper.equals("B2") || upper.equals("BILIK 2")) {
            if (upper.equals("P2") || upper.equals("B2") || upper.equals("BILIK 2")) {
                Chapter ch = state.getCurrentChapter();
                if (ch != null && ch.getPatients().size() > 1) {
                    focusedPatientIndex = 1;
                }
            } else {
                switchPatientNext(state);
            }
            return null;
        }

        // 3. Match Hotkeys directly (e.g. V, I, O, A, L, K, P, S, X, etc.)
        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            if (upper.equals(act.getHotkey())) {
                selectedActionIndex = i;
                return executeActionItem(state, act);
            }
        }

        // 4. Navigation: Up / Down arrow keys
        if (NotesMenu.isUp(raw)) {
            selectedActionIndex = (selectedActionIndex - 1 + actions.size()) % actions.size();
            return null;
        }
        if (NotesMenu.isDown(raw)) {
            selectedActionIndex = (selectedActionIndex + 1) % actions.size();
            return null;
        }

        // 5. Direct typed command fallback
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
