package commands;

import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class MsgAliceCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        Chapter chapter = state.getCurrentChapter();
        if (chapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("SALURAN TERMINAL PRIBADI TIDAK DAPAT DIAKSES."));
        }

        chapter.setAliceMessageRead(true);
        state.log("Membaca surat pribadi Alice (Chapter " + chapter.getChapterNumber() + ").");

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n================= [ TERMINAL PRIBADI // ENCRYPTED P2P ] ================\n"));
        sb.append(ConsoleFormatter.system("PENERIMA: OPERATOR #04-K (JULIAN MERCER)\n"));
        sb.append(ConsoleFormatter.system("PENGIRIM: ALICE MERCER [DISTRIK KARANTINA LUAR // BLOK C-14]\n"));
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        sb.append(ConsoleFormatter.narrative(chapter.getAliceMessage())).append("\n");
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));

        if (chapter.getChapterNumber() == 3 && state.isNewGamePlus()) {
            sb.append(ConsoleFormatter.alert("[INGATAN SIKLUS SEBELUMNYA DIAKTIFKAN]:\n"));
            sb.append(ConsoleFormatter.warning("Kau tahu apartemen Alice di Blok C-14 akan diserbu kawanan Hollow bulan depan!\n"));
            sb.append(ConsoleFormatter.warning("Gunakan perintah rahasia: WARN_EVAC [C-14] untuk menyelamatkannya lebih awal!\n"));
            sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        }

        sb.append(ConsoleFormatter.faint("[TRANSMISI DITUTUP]"));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "MSG_ALICE";
    }

    @Override
    public String getDescription() {
        return "Buka terminal pribadi untuk membaca transmisi kabar dari adikmu, Alice.";
    }

    @Override
    public String getUsage() {
        return "MSG_ALICE";
    }
}
