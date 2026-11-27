package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class MonitorCellCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien atau Bilik. Contoh: MONITOR_CELL #0104"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("SUBJEK ATAU BILIK '" + target + "' TIDAK TERDETEKSI."));
        }

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.warning("\n[MENGHUBUNGKAN SENSOR AUDIO & MIKROFON ISOLASI " + p.getIsolationChamber() + "...]\n"));
        sb.append(ConsoleFormatter.faint("[DESISAN STATIS... SUARA DERIT KAYU DAN NAFAS TERENGAH-ENGAH...]\n"));
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        sb.append(ConsoleFormatter.color(">> " + p.getName().toUpperCase() + " (" + p.getSubjectId() + "):\n", ConsoleFormatter.BRIGHT_GREEN));
        sb.append(ConsoleFormatter.narrative("\"" + p.getDialogueAudio() + "\"\n"));
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        sb.append(ConsoleFormatter.faint("[AUDIO FEED TERMINATED]"));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "MONITOR_CELL";
    }

    @Override
    public String getDescription() {
        return "Dengarkan sensor audio dan mikrofon bilik isolasi secara langsung.";
    }

    @Override
    public String getUsage() {
        return "MONITOR_CELL [#ID / NAMA / BILIK]";
    }
}
