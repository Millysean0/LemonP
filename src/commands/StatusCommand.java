package commands;

import core.GameState;
import utils.ConsoleFormatter;

public class StatusCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n================== [ STATUS SISTEM & PROFIL OPERATOR ] ==================\n"));
        sb.append(ConsoleFormatter.system(state.getPlayer().getDisplayInfo())).append("\n");
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        if (state.getCurrentChapter() != null) {
            sb.append(ConsoleFormatter.narrative(String.format("CHAPTER AKTIF       : %d - %s (%s)\n",
                state.getCurrentChapter().getChapterNumber(),
                state.getCurrentChapter().getTitle(),
                state.getCurrentChapter().getMonthYear())));
            sb.append(ConsoleFormatter.system(String.format("KUOTA XYLO-SERUM    : %d DOSIS TERSISA\n",
                state.getCurrentChapter().getRemainingSerumQuota())));
        }
        sb.append(ConsoleFormatter.narrative(String.format("STATUS STABILIZER-X : %s\n",
            state.getPlayer().hasStabilizerX() ? ConsoleFormatter.phosphor("TERSEDIA DALAM PENYIMPANAN") : ConsoleFormatter.faint("TIDAK ADA"))));
        sb.append(ConsoleFormatter.narrative(String.format("MODE PERMAINAN      : %s\n",
            state.isNewGamePlus() ? ConsoleFormatter.alert("NEW GAME+ [REKAYASA MEMORI AKTIF]") : ConsoleFormatter.faint("STANDARD PLAYTHROUGH"))));
        sb.append(ConsoleFormatter.phosphor("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "STATUS";
    }

    @Override
    public String getDescription() {
        return "Cek ringkasan profil operator, sisa kuota, dan inventaris.";
    }

    @Override
    public String getUsage() {
        return "STATUS";
    }
}
