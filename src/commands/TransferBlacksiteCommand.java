package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import endings.Ending;
import endings.EndingType;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class TransferBlacksiteCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (state.getCurrentChapter() != null && state.getCurrentChapter().getChapterNumber() < 4) {
            return new CommandResult(false, ConsoleFormatter.alert("PERINTAH TIDAK DIKENAL ATAU AKSES DITOLAK (Dibutuhkan Otorisasi Blacksite Chapter 4+)."));
        }

        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien. Contoh: TRANSFER_BLACKSITE #0401"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("PASIEN '" + target + "' TIDAK DITEMUKAN PADA ANTREAN."));
        }

        if (p.isProcessed()) {
            return new CommandResult(false, ConsoleFormatter.warning("PASIEN INI SUDAH DIPROSES SEBELUMNYA (" + p.getStatus() + ")."));
        }

        // Special check for Chapter 5: Alice sold to Blacksite -> Ending 4
        if (currentChapter.getChapterNumber() == 5 && (p.getName().contains("Alice") || p.getSubjectId().equalsIgnoreCase("#0501") || target.equalsIgnoreCase("ALICE"))) {
            p.setStatus(Patient.PatientStatus.TRANSFERRED);
            state.getPlayer().incrementTransfersDone();
            state.getPlayer().addCredits(8000);

            StringBuilder sb = new StringBuilder();
            sb.append(ConsoleFormatter.alert("\n========================================================================\n"));
            sb.append(ConsoleFormatter.alert(" [LIFT BAWAH TANAH AKTIF // TRANSFER SUBJEK RAHASIA A-01]\n"));
            sb.append(ConsoleFormatter.alert("========================================================================\n"));
            sb.append(ConsoleFormatter.narrative("Kau memasukkan kode transfer darurat untuk Bilik 01.\n"));
            sb.append(ConsoleFormatter.narrative("Alice menatap kosong saat peti kriogenik tertutup perlahan di hadapannya.\n"));
            sb.append(ConsoleFormatter.system(">> VESPER-NULL: 'KREDIT DITRANSFER. TIKET BUNKER VIP ELYSIUM DIKIRIM KE AKUNMU, MERCER.'\n"));
            sb.append(ConsoleFormatter.alert("========================================================================"));

            state.triggerEnding(new Ending(
                EndingType.ENDING_4_SUBJECT_A01,
                "Julian Mercer menjual adiknya sendiri kepada sindikat militer demi tiket evakuasi bunker mewah Elysium.",
                "Pengkhianatan paling hina demi keselamatan diri sendiri. Alice dijadikan senjata biologis mengerikan."
            ));
            return new CommandResult(true, sb.toString(), false, true);
        }

        // Standard Transfer
        p.setStatus(Patient.PatientStatus.TRANSFERRED);
        state.getPlayer().incrementTransfersDone();
        state.getPlayer().addCredits(8000);
        state.getPlayer().modifyMorality(-25);
        state.getPlayer().modifySanity(-15);
        state.log("TRANSFER BLACKSITE " + p.getSubjectId() + " -> +8000 CR, -25 Moral, -15 Sanity.");

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.warning("\n========================================================================\n"));
        sb.append(ConsoleFormatter.warning(" [PROTOKOL GELAP // TRANSFER KE FASILITAS EKSPERIMEN MILITER]\n"));
        sb.append(ConsoleFormatter.warning("========================================================================\n"));
        sb.append(ConsoleFormatter.system(String.format("Subjek %s (%s) dialihkan ke lift bawah tanah menuju lab rahasia.\n", p.getSubjectId(), p.getName())));
        sb.append(ConsoleFormatter.phosphor("[REKENING PRIBADI]: +8.000 KREDIT DITERIMA DARI SINDIKAT VESPER-NULL.\n"));
        sb.append(ConsoleFormatter.alert("[SANITY -15]: Menjual manusia hidup untuk bahan eksperimen mengikis jiwamu.\n"));
        sb.append(ConsoleFormatter.warning("========================================================================"));

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "TRANSFER_BLACKSITE";
    }

    @Override
    public String getDescription() {
        return "Kirim pasien stadium lanjut ke sindikat eksperimen militer (+8.000 Kredit, Sanity -15).";
    }

    @Override
    public String getUsage() {
        return "TRANSFER_BLACKSITE [#ID / NAMA]";
    }
}
