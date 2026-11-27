package commands;

import core.GameState;
import utils.ConsoleFormatter;

public class HelpCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n==================== [ BANTUAN SISTEM TRIASE & KONTROL ] ====================\n"));
        sb.append(ConsoleFormatter.system("NAVIGASI PANEL TINDAKAN & SPECIAL KEYS:\n"));
        sb.append(ConsoleFormatter.phosphor("  * [W / S] atau [Panah Atas/Bawah] : ") + ConsoleFormatter.narrative("Sorot pilihan tindakan ke atas / ke bawah.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [Tab / < / >]                   : ") + ConsoleFormatter.narrative("Ganti bilik target pasien yang sedang diperiksa.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [Enter]                         : ") + ConsoleFormatter.narrative("Eksekusi pilihan tindakan yang sedang disorot [>].\n"));
        sb.append(ConsoleFormatter.phosphor("  * [N] atau [C] (CATATAN)          : ") + ConsoleFormatter.narrative("Buka MENU CATATAN (Rekam medis, surat Alice, manual patologi).\n"));
        sb.append(ConsoleFormatter.phosphor("  * [S] (SIMPAN / SAVE)             : ") + ConsoleFormatter.narrative("Simpan kemajuan permainan saat ini ke file save aktif.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [V] (CHECK VITALS)              : ") + ConsoleFormatter.narrative("Shortcut periksa biometrik, suhu & % lignifikasi pasien.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [I] (INSPECT)                   : ") + ConsoleFormatter.narrative("Shortcut buka riwayat sosial dan latar belakang pasien.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [O] (OBROL / INTERKOM)          : ") + ConsoleFormatter.narrative("Shortcut dengarkan audio & obrolan bilik isolasi.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [A] (APPROVE)                   : ") + ConsoleFormatter.narrative("Shortcut suntikkan 1 dosis Xylo-Serum ke pasien aktif.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [L] (LEMON)                     : ") + ConsoleFormatter.narrative("Shortcut musnahkan pasien aktif dengan insinerator 1.200 C.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [K] (COMMS)                     : ") + ConsoleFormatter.narrative("Shortcut cek pesan masuk dan transmisi militer.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [P] (ALICE)                     : ") + ConsoleFormatter.narrative("Shortcut buka surat dan pesan pribadi dari Alice.\n"));
        sb.append(ConsoleFormatter.phosphor("  * [X] (NEXT)                      : ") + ConsoleFormatter.narrative("Selesaikan triase bulan ini dan lanjut ke chapter berikutnya.\n"));

        if (state.getCurrentChapter() != null && state.getCurrentChapter().getChapterNumber() >= 4) {
            sb.append(ConsoleFormatter.phosphor("  * [T] (TRANSFER)                  : ") + ConsoleFormatter.warning("Transfer pasien ke sindikat Blacksite (+8.000 Kredit).\n"));
            sb.append(ConsoleFormatter.phosphor("  * [B] (STABILIZER)                : ") + ConsoleFormatter.warning("Beli Stabilizer-X dari sindikat seharga 12.000 Kredit.\n"));
        }

        if (state.isNewGamePlus()) {
            sb.append(ConsoleFormatter.alert("\nTINDAKAN KHUSUS NEW GAME+ (REKAYASA MEMORI SIKLUS LALU):\n"));
            sb.append(ConsoleFormatter.alert("  * [W] (WARN_EVAC)                 : ") + ConsoleFormatter.narrative("(Chapter 3) Peringatkan Alice di Blok C-14 agar segera mengungsi.\n"));
            sb.append(ConsoleFormatter.alert("  * [Y] (SYNTHESIZE)                : ") + ConsoleFormatter.narrative("(Chapter 5) Duplikasi dosis vaksin Xylo-Serum.\n"));
            sb.append(ConsoleFormatter.alert("  * [R] (BROADCAST)                 : ") + ConsoleFormatter.narrative("(Chapter 5) Siarkan bukti korupsi Thorne ke saluran garnisun.\n"));
        }

        sb.append(ConsoleFormatter.phosphor("  * [STATUS]                        : ") + ConsoleFormatter.narrative("Cek ringkasan profil operator (Sanity, Dana, Kuota).\n"));
        sb.append(ConsoleFormatter.phosphor("  * [EXIT / Q]                      : ") + ConsoleFormatter.narrative("Keluar dari terminal permainan.\n"));
        sb.append(ConsoleFormatter.phosphor("=============================================================================="));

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
