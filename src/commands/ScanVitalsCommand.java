package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class ScanVitalsCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien. Contoh: SCAN_VITALS #0104"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("PASIEN '" + target + "' TIDAK DITEMUKAN."));
        }

        int lig = p.getLignificationPercentage();
        p.setVitalsScanned(true);
        state.log(String.format("Scan %s (%s): Lignifikasi %d%%, Suhu %.1fC.", p.getSubjectId(), p.getName(), lig, p.getTemperature()));
        String ligColor = lig > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN;
        String warningText = lig > 45 
            ? ConsoleFormatter.alert("[PERINGATAN PROTOKOL]: LIGNIFIKASI MELEBIHI AMBANG BATAS 45%! JARINGAN SARAF TELAH MEMBATU.")
            : ConsoleFormatter.system("[DIAGNOSA MEDIS]: DI BAWAH AMBANG BATAS 45%. SUBJEK RESPONSIF TERHADAP XYLO-SERUM.");

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n================== [ PEMINDAIAN BIOMETRIK REAL-TIME ] ==================\n"));
        sb.append(ConsoleFormatter.system(String.format("SUBJEK              : %s (%s)\n", p.getSubjectId(), p.getName())));
        sb.append(ConsoleFormatter.narrative(String.format("SUHU TUBUH          : %.1f°C %s\n", p.getTemperature(), p.getTemperature() > 38.5 ? ConsoleFormatter.alert("[DEMAM SPORA]") : "")));
        sb.append(ConsoleFormatter.narrative(String.format("DETAK JANTUNG       : %d bpm %s\n", p.getHeartRate(), p.getHeartRate() > 120 ? ConsoleFormatter.warning("[RITME BERONGGA]") : "")));
        sb.append(String.format("INDEKS LIGNIFIKASI  : %s%d%%%s\n", ligColor, lig, ConsoleFormatter.RESET));
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        sb.append(warningText).append("\n");
        sb.append(ConsoleFormatter.phosphor("========================================================================"));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "SCAN_VITALS";
    }

    @Override
    public String getDescription() {
        return "Cek suhu tubuh, detak jantung berongga, dan persentase lignifikasi jaringan.";
    }

    @Override
    public String getUsage() {
        return "SCAN_VITALS [#ID / NAMA]";
    }
}
