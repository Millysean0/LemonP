package commands.ngplus;

import commands.CommandResult;
import commands.TerminalCommand;
import core.GameState;
import utils.ConsoleFormatter;

/**
 * NG+ exclusive command used in Chapter 3 to warn Alice in Block C-14 early.
 */
public class WarnEvacCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (!state.isNewGamePlus()) {
            return new CommandResult(false, ConsoleFormatter.alert("PERINTAH TIDAK TERSEDIA (Hanya terbuka di siklus New Game+)."));
        }

        if (state.getCurrentChapter() == null || state.getCurrentChapter().getChapterNumber() != 3) {
            return new CommandResult(false, ConsoleFormatter.warning("Perintah ini hanya dapat dikirim saat anomali transmisi di Chapter 3."));
        }

        if (state.getPlayer().isWarnedEvac()) {
            return new CommandResult(false, ConsoleFormatter.warning("PERINGATAN EVAKUASI SUDAH PERNAH DIKIRIM KE ALICE."));
        }

        state.getPlayer().setWarnedEvac(true);

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.alert("\n========================================================================\n"));
        sb.append(ConsoleFormatter.alert(" [TRANSMISI DARURAT PRIBADI // BYPASS ENKRIPSI BLOK C-14]\n"));
        sb.append(ConsoleFormatter.alert("========================================================================\n"));
        sb.append(ConsoleFormatter.system(">> MENGIRIM PESAN DENGAN PRIORITAS MERAH TERTINGGI KE TERMINAL ALICE:\n\n"));
        sb.append(ConsoleFormatter.narrative("\"Alice, dengarkan kakak sekarang juga! Jangan tunggu musim semi.\n"));
        sb.append(ConsoleFormatter.narrative("Blok C-14 akan jebol! Kemasi barang-barang pentingmu, kenakan masker dobel,\n"));
        sb.append(ConsoleFormatter.narrative("dan segera mengungsi menuju terowongan drainase barat benteng!\"\n\n"));
        sb.append(ConsoleFormatter.phosphor(">> RESPONS ALICE TERENKRIPSI: 'Kak... aku dengar suara tembakan di lantai bawah...\n"));
        sb.append(ConsoleFormatter.phosphor("   Aku sudah lari lewat tangga darurat barat sekarang! Terima kasih sudah ingatkan aku, Kak!'\n"));
        sb.append(ConsoleFormatter.phosphor("------------------------------------------------------------------------\n"));
        sb.append(ConsoleFormatter.system("[TAKDIR BERUBAH]: Alice berhasil mengungsi lebih awal. Paparan spora berkurang drastis!\n"));
        sb.append(ConsoleFormatter.alert("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "WARN_EVAC";
    }

    @Override
    public String getDescription() {
        return "(NG+ Only) Peringatkan Alice di Blok C-14 agar segera mengungsi sebelum serbuan Hollow.";
    }

    @Override
    public String getUsage() {
        return "WARN_EVAC [C-14]";
    }
}
