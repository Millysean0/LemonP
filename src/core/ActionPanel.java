package core;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import commands.CommandResult;
import utils.ConsoleFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Interactive Action Panel system that turns the command prompt into
 * a visual action choice panel with Arrow Key navigation and Special Hotkeys.
 */
public class ActionPanel {
    public static class ActionItem {
        private String hotkey;
        private String label;
        private String commandFormat; // e.g. "SCAN_VITALS %s", "CHECK_COMMS"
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

    /**
     * Builds list of relevant action choices based on current chapter and NG+ status.
     */
    public List<ActionItem> buildActionList(GameState state) {
        List<ActionItem> list = new ArrayList<>();
        Chapter ch = state.getCurrentChapter();
        int chNum = ch != null ? ch.getChapterNumber() : 1;

        list.add(new ActionItem("V", "Periksa Biometrik (Check Vitals)", "SCAN_VITALS %s", true));
        list.add(new ActionItem("I", "Buka Berkas Riwayat (Inspect Dossier)", "INSPECT %s", true));
        list.add(new ActionItem("O", "Obrol / Dengarkan Interkom (Monitor Cell Audio)", "MONITOR_CELL %s", true));
        list.add(new ActionItem("A", "Suntik 1 Dosis Xylo-Serum (Approve Patient)", "APPROVE %s", true));
        list.add(new ActionItem("L", "Musnahkan dgn Insinerator 1.200°C (LEMON)", "LEMON %s", true));

        if (chNum >= 4) {
            list.add(new ActionItem("T", "Transfer Sindikat Blacksite (+8.000 CR)", "TRANSFER_BLACKSITE %s", true));
            list.add(new ActionItem("B", "Beli Stabilizer-X dari Pasar Gelap (12.000 CR)", "BUY_STABILIZER", false));
        }

        list.add(new ActionItem("K", "Cek Transmisi Garnisun & Komunikasi", "CHECK_COMMS", false));
        list.add(new ActionItem("P", "Buka Terminal Pesan Pribadi Alice", "MSG_ALICE", false));
        list.add(new ActionItem("N", "Buka Menu Catatan & Arsip Rekam Medis", "NOTES_MENU", false));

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
     * Renders the interactive panel with target selector and highlighted choices.
     */
    public void displayPanel(GameState state) {
        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) return;

        List<Patient> patients = currentChapter.getPatients();
        if (patients.isEmpty()) return;

        // Ensure focused index is within bounds
        if (focusedPatientIndex >= patients.size()) {
            focusedPatientIndex = 0;
        }

        Patient target = patients.get(focusedPatientIndex);
        // If current patient is already processed, auto-advance focus to next pending patient if any
        if (target.isProcessed()) {
            for (int i = 0; i < patients.size(); i++) {
                if (!patients.get(i).isProcessed()) {
                    focusedPatientIndex = i;
                    target = patients.get(i);
                    break;
                }
            }
        }

        // Render Patient Selector Tabs
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
        System.out.println(ConsoleFormatter.system(">> PILIH BILIK PASIEN [Gunakan ← / → atau Tab / Angka untuk ganti target]:"));
        StringBuilder tabs = new StringBuilder();
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);
            String statusMarker = switch (p.getStatus()) {
                case PENDING -> "[MENUNGGU]";
                case APPROVED -> "[TEROBATI]";
                case LEMONED -> "[DIMUSNAHKAN]";
                case TRANSFERRED -> "[DITRANSFER]";
            };

            if (i == focusedPatientIndex) {
                tabs.append(ConsoleFormatter.color(String.format(" ▶ [%d] %s: %s (%d%%) %s ◀ ",
                    i + 1, p.getIsolationChamber(), p.getName(), p.getLignificationPercentage(), statusMarker),
                    ConsoleFormatter.BRIGHT_GREEN));
            } else {
                tabs.append(ConsoleFormatter.faint(String.format("   [%d] %s: %s (%d%%) %s ",
                    i + 1, p.getIsolationChamber(), p.getName(), p.getLignificationPercentage(), statusMarker)));
            }
        }
        System.out.println(tabs.toString());
        ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.GREEN);

        // Render Action Choices
        List<ActionItem> actions = buildActionList(state);
        if (selectedActionIndex >= actions.size()) {
            selectedActionIndex = 0;
        }

        System.out.println(ConsoleFormatter.phosphor(String.format(
            "PANEL TINDAKAN UNTUK: %s [%s] (Sisa Serum: %d | Sanity: %d%%)",
            target.getName().toUpperCase(), target.getSubjectId(),
            currentChapter.getRemainingSerumQuota(), state.getPlayer().getSanity()
        )));

        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            String hotkeyBadge = "[" + act.getHotkey() + "]";
            if (i == selectedActionIndex) {
                System.out.println(ConsoleFormatter.color(String.format(
                    "  ▶ %-4s %-48s ◀", hotkeyBadge, act.getLabel()
                ), ConsoleFormatter.BRIGHT_GREEN));
            } else {
                System.out.println(String.format(
                    "    %-4s %-48s", ConsoleFormatter.system(hotkeyBadge), ConsoleFormatter.narrative(act.getLabel())
                ));
            }
        }

        ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.GRAY);
        System.out.println(ConsoleFormatter.faint(
            "TOMBOL PINTAS: [↑/↓] Sorot | [Enter] Eksekusi | [←/→/Tab] Ganti Pasien | [N] Catatan | [H] Bantuan | [Q] Keluar"
        ));
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
    }

    /**
     * Translates interactive input (arrow keys, hotkeys, or typed command) into executable command string.
     */
    public String resolveCommand(GameState state, String input) {
        if (input == null) return null;
        String raw = input.trim();
        List<ActionItem> actions = buildActionList(state);

        if (raw.isEmpty()) {
            // Enter on highlighted action!
            if (selectedActionIndex >= 0 && selectedActionIndex < actions.size()) {
                return executeActionItem(state, actions.get(selectedActionIndex));
            }
            return "";
        }

        String upper = raw.toUpperCase();

        // 1. Direct Special Keys: Notes
        if (upper.equals("N") || upper.equals("C") || upper.equals("CATATAN") || upper.equals("NOTES")) {
            notesMenu.openMenu();
            return null;
        }

        // 2. Direct Switch Patient
        if (NotesMenu.isLeft(raw)) {
            switchPatientPrev(state);
            return null;
        }
        if (NotesMenu.isRight(raw)) {
            switchPatientNext(state);
            return null;
        }

        // 3. Match Hotkeys or 1..N numbers directly
        for (int i = 0; i < actions.size(); i++) {
            ActionItem act = actions.get(i);
            if (upper.equals(act.getHotkey()) || upper.equals(String.valueOf(i + 1))) {
                selectedActionIndex = i;
                return executeActionItem(state, act);
            }
        }

        // 4. Navigation: Up / Down arrows
        if (NotesMenu.isUp(raw)) {
            selectedActionIndex = (selectedActionIndex - 1 + actions.size()) % actions.size();
            return null;
        }
        if (NotesMenu.isDown(raw)) {
            selectedActionIndex = (selectedActionIndex + 1) % actions.size();
            return null;
        }

        // 5. Direct typed command fallback (e.g. user typed "APPROVE #0104" or "SCAN_VITALS #0105")
        return raw;
    }

    private boolean isNumberAction(String num, List<ActionItem> actions) {
        try {
            int n = Integer.parseInt(num);
            return n >= 1 && n <= actions.size();
        } catch (NumberFormatException e) {
            return false;
        }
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
