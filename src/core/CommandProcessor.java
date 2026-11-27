package core;

import commands.*;
import commands.ngplus.*;
import utils.ConsoleFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * CommandProcessor dispatches raw player strings to concrete TerminalCommand objects.
 * Applies the Command design pattern and handles command routing.
 */
public class CommandProcessor {
    private Map<String, TerminalCommand> commandRegistry;

    public CommandProcessor() {
        commandRegistry = new HashMap<>();
        registerCommand(new InspectCommand());
        registerCommand(new ScanVitalsCommand());
        registerCommand(new MonitorCellCommand());
        registerCommand(new ApproveCommand());
        registerCommand(new LemonCommand());
        registerCommand(new CheckCommsCommand());
        registerCommand(new MsgAliceCommand());
        registerCommand(new TransferBlacksiteCommand());
        registerCommand(new BuyStabilizerCommand());
        registerCommand(new StatusCommand());
        registerCommand(new HelpCommand());
        registerCommand(new NotesCommand());
        registerCommand(new SaveCommand());

        // NG+ exclusive commands
        registerCommand(new WarnEvacCommand());
        registerCommand(new SynthesizeVaccineCommand());
        registerCommand(new BroadcastTruthCommand());
    }

    public void registerCommand(TerminalCommand command) {
        commandRegistry.put(command.getCommandName().toUpperCase(), command);
    }

    public CommandResult processInput(GameState state, String rawInput) {
        if (rawInput == null || rawInput.trim().isEmpty()) {
            return new CommandResult(false, "");
        }

        String trimmed = rawInput.trim();
        String[] tokens = trimmed.split("\\s+");
        String cmdKeyword = tokens[0].toUpperCase();

        String[] args = new String[tokens.length - 1];
        System.arraycopy(tokens, 1, args, 0, tokens.length - 1);

        // Special system commands
        if (cmdKeyword.equals("NEXT")) {
            return handleNextCommand(state);
        } else if (cmdKeyword.equals("EXIT") || cmdKeyword.equals("QUIT")) {
            state.setGameOver(true);
            return new CommandResult(true, ConsoleFormatter.alert("[TERMINAL SHUTTING DOWN... SECTOR 04 OFFLINE]"));
        }

        TerminalCommand cmd = commandRegistry.get(cmdKeyword);
        if (cmd == null) {
            return new CommandResult(false, ConsoleFormatter.alert(
                "PERINTAH '" + cmdKeyword + "' TIDAK DIKENAL. Ketik 'HELP' untuk melihat daftar perintah protokol."
            ));
        }

        return cmd.execute(state, args);
    }

    private CommandResult handleNextCommand(GameState state) {
        if (state.getCurrentChapter() == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER BERJALAN."));
        }

        boolean canComplete = state.getCurrentChapter().checkChapterCompletion(state);
        if (!canComplete) {
            return new CommandResult(false, ConsoleFormatter.warning(
                "TIDAK DAPAT PINDAH CHAPTER: Masih ada pasien dalam antrean yang belum diproses (APPROVE / LEMON / TRANSFER)!"
            ));
        }

        state.setChapterTransitionPending(true);
        return new CommandResult(true, ConsoleFormatter.system("[PROTOKOL BULAN INI SELESAI. MEMINDAHKAN SISTEM KE CHAPTER BERIKUTNYA...]"), true, false);
    }

    public Map<String, TerminalCommand> getCommandRegistry() {
        return commandRegistry;
    }
}
