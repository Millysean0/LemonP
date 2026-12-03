package commands;

import core.GameState;
import utils.ConsoleFormatter;

public class BuyStabilizerCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (state.getCurrentChapter() != null && state.getCurrentChapter().getChapterNumber() < 4) {
            return new CommandResult(false, ConsoleFormatter.alert("PERINTAH TIDAK DIKENAL. (Sindikat pasar gelap belum menyusup ke saluran terminal)."));
        }

        if (state.getPlayer().hasStabilizerX()) {
            return new CommandResult(false, ConsoleFormatter.warning("ANDA SUDAH MEMILIKI STABILIZER-X DALAM PENYIMPANAN PRIBADI."));
        }

        int cost = 12000;
        if (state.getPlayer().getCredits() < cost) {
            return new CommandResult(false, ConsoleFormatter.alert(
                String.format("DANA TIDAK MENCUKUPI! Harga Stabilizer-X: %d Kredit. Saldo Anda: %d Kredit.", cost, state.getPlayer().getCredits())
            ));
        }

        state.getPlayer().deductCredits(cost);
        state.getPlayer().setHasStabilizerX(true);
        state.setStabilizerPurchased(true);
        state.getPlayer().modifyMorality(-10);
        state.log("Membeli Stabilizer-X pasar gelap (-12.000 CR, -10 Moral).");

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.warning("\n========================================================================\n"));
        sb.append(ConsoleFormatter.warning(" [TRANSAKSI PASAR GELAP // PEMBELIAN STABILIZER-X BERHASIL]\n"));
        sb.append(ConsoleFormatter.warning("========================================================================\n"));
        sb.append(ConsoleFormatter.system("-12.000 KREDIT DIPOTONG DARI SALDO PRIBADI.\n"));
        sb.append(ConsoleFormatter.narrative("Paket kecil berisi ampul 'Stabilizer-X' telah diselundupkan ke laci bawah mejamu.\n"));
        sb.append(ConsoleFormatter.system(">> VESPER-NULL: 'Gunakan dengan bijak, Julian. Obat ini mampu menahan lignifikasi otak stadium akhir.'\n"));
        sb.append(ConsoleFormatter.warning("========================================================================"));

        return new CommandResult(true, sb.toString());
    }

    @Override
    public String getCommandName() {
        return "BUY_STABILIZER";
    }

    @Override
    public String getDescription() {
        return "Beli ampul Stabilizer-X dari sindikat pasar gelap Vesper-Null (Harga: 12.000 Kredit).";
    }

    @Override
    public String getUsage() {
        return "BUY_STABILIZER";
    }
}
