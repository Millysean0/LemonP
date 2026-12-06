package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import endings.Ending;
import endings.EndingType;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class LemonCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien. Contoh: LEMON #0104"));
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

        if (p.isProcessed()) {
            return new CommandResult(false, ConsoleFormatter.warning("PASIEN INI SUDAH DIPROSES SEBELUMNYA (" + p.getStatus() + ")."));
        }

        if (!p.isVitalsScanned() || !p.isDossierInspected()) {
            return new CommandResult(false, ConsoleFormatter.alert("SYARAT BELUM LENGKAP: Cek kondisi [V] dan baca berkas [I] pasien terlebih dahulu!"));
        }

        p.setStatus(Patient.PatientStatus.LEMONED);
        state.getPlayer().incrementLemonsExecuted();

        int sanityLoss = 5;
        int moralDelta = -2;
        if (p.getSubjectId().equals("#0001")) { // Marcus Boyd in tutorial
            sanityLoss = 10;
            moralDelta = -10;
        } else if (p.getSubjectId().equals("#0212")) { // Sarah Jenkins burned!
            sanityLoss = 30;
            moralDelta = -25;
        } else if (p.getLignificationPercentage() <= 45) { // Below 45% threshold: salvageable human burned!
            sanityLoss = 15;
            moralDelta = -15;
        }

        state.getPlayer().modifyMorality(moralDelta);
        state.getPlayer().modifySanity(-sanityLoss);
        state.log(String.format("LEMON %s (%s) -> Sanity -%d, Moral %+d.", p.getSubjectId(), p.getName(), sanityLoss, moralDelta));

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.alert("\n========================================================================\n"));
        sb.append(ConsoleFormatter.alert(" [PLASMA INCINERATOR ACTIVATED // 1.200 C CHAMBER PURGE]\n"));
        sb.append(ConsoleFormatter.alert("========================================================================\n"));
        sb.append(ConsoleFormatter.narrative(String.format("Katup bahan bakar terbuka ke bilik %s.\n", p.getIsolationChamber())));
        sb.append(ConsoleFormatter.faint("Suara jeritan teredam dinding baja kedap suara saat nyala api plasma membakar tubuh " + p.getName() + "...\n"));
        sb.append(ConsoleFormatter.color(String.format("[SUBJECT %s PURGED. BIOMASS REDUCED TO ASH. SANITY -%d]\n", p.getSubjectId(), sanityLoss), ConsoleFormatter.BRIGHT_RED));
        sb.append(ConsoleFormatter.alert("========================================================================"));

        if (p.getSubjectId().equals("#0001")) {
            sb.append(ConsoleFormatter.alert("\n\n[KOMENTAR DIREKTUR MARCUS THORNE]:\n"));
            sb.append(ConsoleFormatter.system("\"Kau membakar relawan simulasi yang lignifikasinya hanya 22%? Kejam dan pemborosan serum...\n" +
                "Namun di benteng ini, kelebihan kehati-hatian lebih bisa ditoleransi daripada kebocoran infeksi.\n" +
                "Kontrakmu tetap kusetujui, tapi ingat: kuota serummu di lapangan sesungguhnya sangat terbatas!\"\n\n"));
            sb.append(ConsoleFormatter.narrative("[TRANSFER GAJI MASUK]: 1.200 CR dikreditkan ke rekeningmu demi Alice.\n"));
            sb.append(ConsoleFormatter.phosphor("Tekan [X] (NEXT) untuk menyelesaikan sesi prolog dan melanjutkan ke Januari 2053.\n"));
        }

        // Check if sanity hits 0
        if (state.getPlayer().getSanity() <= 0) {
            sb.append("\n").append(SanityEffects.getMadnessOverride());
            state.triggerEnding(new Ending(
                EndingType.ENDING_5_OPEN_THE_GATES,
                "Julian Mercer kehilangan seluruh akal sehatnya. Beban membakar manusia tanpa henti menghancurkan batas kewarasannya.",
                "Kehancuran kewarasan total; kematian di tangan The Hollow terasa seperti kebebasan dari rasa bersalah."
            ));
            return new CommandResult(true, sb.toString(), false, true);
        }

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "LEMON";
    }

    @Override
    public String getDescription() {
        return "Aktifkan insinerator plasma 1.200°C di bilik isolasi untuk memusnahkan subjek.";
    }

    @Override
    public String getUsage() {
        return "LEMON [#ID / NAMA]";
    }
}
