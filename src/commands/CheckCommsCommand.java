package commands;

import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;
import java.util.List;

public class CheckCommsCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        Chapter chapter = state.getCurrentChapter();
        if (chapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA TRANSMISI AKTIF."));
        }

        List<String> comms = chapter.getIncomingComms();
        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n================== [ INCOMING SECURE TRANSMISSIONS ] ==================\n"));
        if (comms.isEmpty()) {
            sb.append(ConsoleFormatter.faint("  Tidak ada pesan transmisi baru pada frekuensi saluran ini.\n"));
        } else {
            for (int i = 0; i < comms.size(); i++) {
                sb.append(ConsoleFormatter.system(String.format("  [TRANSMISI #%02d]\n", i + 1)));
                sb.append(ConsoleFormatter.narrative(comms.get(i))).append("\n");
                if (i < comms.size() - 1) {
                    sb.append(ConsoleFormatter.faint("  --------------------------------------------------------------------\n"));
                }
            }
        }
        sb.append(ConsoleFormatter.phosphor("========================================================================"));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "CHECK_COMMS";
    }

    @Override
    public String getDescription() {
        return "Buka pesan masuk, transmisi atasan, garnisun, suap, dan pasar gelap.";
    }

    @Override
    public String getUsage() {
        return "CHECK_COMMS";
    }
}
