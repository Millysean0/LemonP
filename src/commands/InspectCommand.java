package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class InspectCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien atau Nama. Contoh: INSPECT #0104"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("PASIEN DENGAN IDENTITAS '" + target + "' TIDAK DITEMUKAN PADA ANTREAN INI."));
        }

        p.setDossierInspected(true);
        state.log("Inspect berkas " + p.getSubjectId() + " (" + p.getName() + ").");

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n==================== [ BERKAS RIWAYAT PASIEN ] ====================\n"));
        sb.append(ConsoleFormatter.system(String.format("SUBJEK ID       : %s\n", p.getSubjectId())));
        sb.append(ConsoleFormatter.narrative(String.format("NAMA LENGKAP    : %s\n", p.getName())));
        sb.append(ConsoleFormatter.narrative(String.format("USIA / PROFESI  : %d Tahun / %s\n", p.getAge(), p.getOccupation())));
        sb.append(ConsoleFormatter.narrative(String.format("BILIK ISOLASI   : %s\n", p.getIsolationChamber())));
        sb.append(ConsoleFormatter.faint(String.format("KLASIFIKASI     : %s\n", p.getPatientType())));
        sb.append(ConsoleFormatter.phosphor("--------------------------------------------------------------------\n"));
        sb.append(ConsoleFormatter.narrative(String.format("LATAR BELAKANG SOSIAL & PENGAKUAN:\n\"%s\"\n", p.getSocialHistory())));
        sb.append(ConsoleFormatter.phosphor("===================================================================="));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "INSPECT";
    }

    @Override
    public String getDescription() {
        return "Membuka riwayat sosial, profesi, dan pengakuan lisan pasien.";
    }

    @Override
    public String getUsage() {
        return "INSPECT [#ID / NAMA]";
    }
}
