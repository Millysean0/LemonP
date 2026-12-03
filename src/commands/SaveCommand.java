package commands;

import core.GameState;
import utils.ConsoleFormatter;
import utils.SaveManager;

public class SaveCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        boolean ok = SaveManager.saveActiveGame(state);
        if (ok) {
            state.log("Game disimpan ke slot aktif.");
            return new CommandResult(true, ConsoleFormatter.system(
                "\n[PROGRESS PERMAINAN BERHASIL DISIMPAN!]\n" +
                SaveManager.getActiveSaveSummary() + "\n" +
                "Anda dapat melanjutkan permainan ini kapan saja dari menu utama."
            ));
        } else {
            return new CommandResult(false, ConsoleFormatter.alert("\n[GAGAL MENYIMPAN PERMAINAN]"));
        }
    }

    @Override
    public String getCommandName() {
        return "SAVE";
    }

    @Override
    public String getDescription() {
        return "Simpan kemajuan permainan saat ini ke slot penyimpanan aktif.";
    }

    @Override
    public String getUsage() {
        return "SAVE (atau tekan 'S')";
    }
}
