package commands;

import core.GameState;
import utils.ConsoleFormatter;

public class HelpCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n==================== [ BANTUAN PROTOKOL OPERATOR ] ====================\n"));
        sb.append(ConsoleFormatter.system("PERINTAH STANDAR TERMINAL TRIAGE:\n"));
        sb.append(ConsoleFormatter.phosphor("  INSPECT [#ID]           : ") + ConsoleFormatter.narrative("Buka riwayat sosial, profesi, dan pengakuan lisan pasien.\n"));
        sb.append(ConsoleFormatter.phosphor("  SCAN_VITALS [#ID]       : ") + ConsoleFormatter.narrative("Cek suhu tubuh, detak jantung berongga, dan % lignifikasi.\n"));
        sb.append(ConsoleFormatter.phosphor("  MONITOR_CELL [#ID]      : ") + ConsoleFormatter.narrative("Dengarkan mikrofon & sensor audio bilik isolasi secara langsung.\n"));
        sb.append(ConsoleFormatter.phosphor("  APPROVE [#ID]           : ") + ConsoleFormatter.narrative("Suntikkan 1 dosis Xylo-Serum (-1 kuota serum).\n"));
        sb.append(ConsoleFormatter.phosphor("  LEMON [#ID]             : ") + ConsoleFormatter.narrative("Aktifkan insinerator plasma 1.200°C di bilik isolasi.\n"));
        sb.append(ConsoleFormatter.phosphor("  CHECK_COMMS             : ") + ConsoleFormatter.narrative("Buka pesan masuk dari atasan, militer, suap, dan sindikat.\n"));
        sb.append(ConsoleFormatter.phosphor("  MSG_ALICE               : ") + ConsoleFormatter.narrative("Buka terminal pribadi terenkripsi untuk membaca kabar Alice.\n"));

        if (state.getCurrentChapter() != null && state.getCurrentChapter().getChapterNumber() >= 4) {
            sb.append(ConsoleFormatter.phosphor("  TRANSFER_BLACKSITE [#ID]: ") + ConsoleFormatter.warning("Kirim subjek ke sindikat pasar gelap (+8.000 Kredit).\n"));
            sb.append(ConsoleFormatter.phosphor("  BUY_STABILIZER          : ") + ConsoleFormatter.warning("Beli Stabilizer-X dari sindikat seharga 12.000 Kredit.\n"));
        }

        if (state.isNewGamePlus()) {
            sb.append(ConsoleFormatter.alert("\nPERINTAH EKSKLUSIF NEW GAME+ (REKAYASA MEMORI LALU):\n"));
            sb.append(ConsoleFormatter.alert("  WARN_EVAC [C-14]        : ") + ConsoleFormatter.narrative("(Chapter 3) Peringatkan Alice agar segera evakuasi.\n"));
            sb.append(ConsoleFormatter.alert("  SYNTHESIZE_VACCINE      : ") + ConsoleFormatter.narrative("(Chapter 5) Duplikasi serum dengan fragmen kode lab Vance.\n"));
            sb.append(ConsoleFormatter.alert("  BROADCAST_TRUTH         : ") + ConsoleFormatter.narrative("(Chapter 5) Siarkan bukti korupsi Thorne ke saluran garnisun.\n"));
        }

        sb.append(ConsoleFormatter.phosphor("  STATUS                  : ") + ConsoleFormatter.narrative("Cek status statistik operator saat ini (Sanity, Dana, Kuota).\n"));
        sb.append(ConsoleFormatter.phosphor("  NEXT                    : ") + ConsoleFormatter.narrative("Lanjut ke bulan / chapter berikutnya setelah triase selesai.\n"));
        sb.append(ConsoleFormatter.phosphor("  EXIT                    : ") + ConsoleFormatter.narrative("Keluar dari simulasi terminal.\n"));
        sb.append(ConsoleFormatter.phosphor("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "HELP";
    }

    @Override
    public String getDescription() {
        return "Tampilkan panduan perintah terminal.";
    }

    @Override
    public String getUsage() {
        return "HELP";
    }
}
