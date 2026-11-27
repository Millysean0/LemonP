package commands.ngplus;

import commands.CommandResult;
import commands.TerminalCommand;
import core.GameState;
import utils.ConsoleFormatter;

/**
 * NG+ exclusive command used in Chapter 5 to duplicate vaccine doses using Vance's blueprints.
 */
public class SynthesizeVaccineCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (!state.isNewGamePlus()) {
            return new CommandResult(false, ConsoleFormatter.alert("PERINTAH TIDAK TERSEDIA (Hanya terbuka di siklus New Game+)."));
        }

        if (state.getCurrentChapter() == null || state.getCurrentChapter().getChapterNumber() != 5) {
            return new CommandResult(false, ConsoleFormatter.warning("Sintesis enzim hanya dapat dilakukan saat krisis laboratorium di Chapter 5."));
        }

        if (state.getPlayer().isSynthesizedVaccine()) {
            return new CommandResult(false, ConsoleFormatter.warning("SINTESIS SUDAH DILAKUKAN SEBELUMNYA."));
        }

        state.getPlayer().setSynthesizedVaccine(true);
        // Grant an additional serum dose in current chapter
        state.getCurrentChapter().setRemainingSerumQuota(state.getCurrentChapter().getRemainingSerumQuota() + 1);

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.alert("\n========================================================================\n"));
        sb.append(ConsoleFormatter.alert(" [LABORATORIUM BYPASS // REKAYASA SINTESIS VAKSIN XYLO-BETA]\n"));
        sb.append(ConsoleFormatter.alert("========================================================================\n"));
        sb.append(ConsoleFormatter.system("Mengintegrasikan fragmen data laboratorium Vance dari memori siklus lalu...\n"));
        sb.append(ConsoleFormatter.system("Reaksi katalisator berhasil: 1 DOSIS TAMBAHAN XYLO-SERUM MURNI TERBENTUK!\n"));
        sb.append(ConsoleFormatter.phosphor(String.format("KUOTA SERUM BERTAMBAH MENJADI: %d DOSIS\n", state.getCurrentChapter().getRemainingSerumQuota())));
        sb.append(ConsoleFormatter.narrative("Kini kamu memiliki serum yang cukup untuk Dr. Vance DAN Alice Mercer!\n"));
        sb.append(ConsoleFormatter.alert("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "SYNTHESIZE_VACCINE";
    }

    @Override
    public String getDescription() {
        return "(NG+ Only) Duplikasi formula serum penawar menggunakan fragmen lab Vance (+1 dosis serum).";
    }

    @Override
    public String getUsage() {
        return "SYNTHESIZE_VACCINE";
    }
}
