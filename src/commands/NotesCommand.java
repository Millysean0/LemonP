package commands;

import core.GameState;
import core.NotesMenu;
import utils.ConsoleFormatter;

public class NotesCommand implements TerminalCommand {
    private NotesMenu notesMenu;

    public NotesCommand() {
        this.notesMenu = null;
    }

    public NotesCommand(NotesMenu notesMenu) {
        this.notesMenu = notesMenu;
    }

    public void setNotesMenu(NotesMenu notesMenu) {
        this.notesMenu = notesMenu;
    }

    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (notesMenu != null) {
            notesMenu.openMenu();
            return new CommandResult(true, "");
        }
        return new CommandResult(false, ConsoleFormatter.alert("MENU CATATAN BELUM TERHUBUNG KE TERMINAL."));
    }

    @Override
    public String getCommandName() {
        return "NOTES";
    }

    @Override
    public String getDescription() {
        return "Buka menu arsip rekam medis, surat Alice, dan dokumen rahasia.";
    }

    @Override
    public String getUsage() {
        return "NOTES (atau tekan 'N')";
    }
}
