package commands.ngplus;

import commands.CommandResult;
import commands.TerminalCommand;
import core.GameState;
import utils.ConsoleFormatter;

/**
 * NG+ exclusive command used in Chapter 5 to broadcast Director Thorne's corruption to the Garrison.
 */
public class BroadcastTruthCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (!state.isNewGamePlus()) {
            return new CommandResult(false, ConsoleFormatter.alert("PERINTAH TIDAK TERSEDIA (Hanya terbuka di siklus New Game+)."));
        }

        if (state.getCurrentChapter() == null || state.getCurrentChapter().getChapterNumber() != 5) {
            return new CommandResult(false, ConsoleFormatter.warning("Penyiaran hanya efektif saat jalur komando garnisun terbuka di Chapter 5."));
        }

        if (state.getPlayer().isBroadcastedTruth()) {
            return new CommandResult(false, ConsoleFormatter.warning("PENYIARAN BUKTI KORUPSI SUDAH DILAKUKAN."));
        }

        state.getPlayer().setBroadcastedTruth(true);

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.alert("\n========================================================================\n"));
        sb.append(ConsoleFormatter.alert(" [PENYIARAN AUDIO MASSAL // SALURAN DARURAT GARNISUN MILITER]\n"));
        sb.append(ConsoleFormatter.alert("========================================================================\n"));
        sb.append(ConsoleFormatter.system("Julian memutar rekaman data log rahasia Direktur Marcus Thorne di seluruh pengeras suara benteng:\n\n"));
        sb.append(ConsoleFormatter.narrative("\"...potong 50% jatah serum pasukan garnisun Sektor 04. Alihkan ke konvoi pejabat Distrik Dalam.\n"));
        sb.append(ConsoleFormatter.narrative("Prajurit Vane hanyalah daging penjaga benteng; mereka tidak memerlukan masa depan...\"\n\n"));
        sb.append(ConsoleFormatter.phosphor(">> REAKSI KOMANDAN GARRICK VANE (Saluran Terbuka):\n"));
        sb.append(ConsoleFormatter.phosphor("   \"THORNE, KAU ANJING BIROKRAT KEPARAT! Pasukan, tangkap Thorne dan amankan reaktor!\"\n"));
        sb.append(ConsoleFormatter.phosphor("   \"Julian, kau menyelamatkan nyawa pasukan kami! Aku turunkan pelatuk detonator ini!\"\n"));
        sb.append(ConsoleFormatter.system(">> Dr. Vance berjanji segera meracik obat penstabil bagi Leo Vane setelah laboratorium aman.\n"));
        sb.append(ConsoleFormatter.alert("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "BROADCAST_TRUTH";
    }

    @Override
    public String getDescription() {
        return "(NG+ Only) Siarkan rekaman pemotongan serum oleh Direktur Thorne ke seluruh garnisun.";
    }

    @Override
    public String getUsage() {
        return "BROADCAST_TRUTH";
    }
}
