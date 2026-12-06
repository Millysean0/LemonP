package commands;

import characters.Patient;
import characters.VIPPatient;
import chapters.Chapter;
import core.GameState;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class ApproveCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien. Contoh: APPROVE #0105"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("PASIEN '" + target + "' TIDAK DITEMUKAN."));
        }

        if (p.isProcessed()) {
            return new CommandResult(false, ConsoleFormatter.warning("PASIEN INI SUDAH DIPROSES SEBELUMNYA (" + p.getStatus() + ")."));
        }

        if (!p.isVitalsScanned() || !p.isDossierInspected()) {
            return new CommandResult(false, ConsoleFormatter.alert("SYARAT BELUM LENGKAP: Cek kondisi [V] dan baca berkas [I] pasien terlebih dahulu!"));
        }

        if (currentChapter.getRemainingSerumQuota() <= 0) {
            return new CommandResult(false, ConsoleFormatter.alert("KUOTA XYLO-SERUM HABIS UNTUK BULAN INI! TIDAK BISA MELAKUKAN APPROVE."));
        }

        // Use serum
        currentChapter.useSerum();
        p.setStatus(Patient.PatientStatus.APPROVED);
        state.getPlayer().incrementApprovesDone();

        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n[SYSTEM // PNEUMATIC INJECTOR ACTIVATED]\n"));
        sb.append(ConsoleFormatter.system(String.format("DOSIS XYLO-SERUM DISUNTIKKAN KE BILIK %s (%s - %s)\n", p.getIsolationChamber(), p.getSubjectId(), p.getName())));
        sb.append(ConsoleFormatter.faint("SISA KUOTA SERUM BULAN INI: " + currentChapter.getRemainingSerumQuota() + " DOSIS\n"));

        // Special effects based on patient
        if (p.getSubjectId().equals("#0001")) { // Marcus Boyd (Prologue Tutorial)
            sb.append(ConsoleFormatter.phosphor("\n[EVALUASI DIREKTUR MARCUS THORNE]:\n"));
            sb.append(ConsoleFormatter.system("\"Keputusan tepat, Mercer. Lignifikasi 22% berhasil dinetralkan.\n" +
                "Kau terbukti mampu mematuhi batas ambang regulasi 45% dengan disiplin sains.\n" +
                "Sertifikasimu disahkan. Selamat datang di Sektor 04, Petugas Triase #04-K.\"\n\n"));
            sb.append(ConsoleFormatter.narrative("[TRANSFER GAJI MASUK]: 1.200 CR telah ditransfer ke rekeningmu.\n" +
                "Paket darurat Filter Udara HEPA-9 telah dikirimkan ke Alice di Distrik Luar.\n"));
            sb.append(ConsoleFormatter.phosphor("Tekan [X] (NEXT) untuk menyelesaikan sesi prolog dan memulai tugas triase resmi Januari 2053.\n"));
        } else if (p.getSubjectId().equals("#0211")) { // Damian Kerr (VIP bribe)
            VIPPatient vip = (VIPPatient) p;
            state.getPlayer().incrementBribesAccepted();
            state.getPlayer().addCredits(vip.getBribeAmount());
            state.getPlayer().modifyMorality(-30);
            state.getPlayer().modifySanity(-25);
            state.setDamianBribed(true);
            state.log("SUAP DITERIMA: Damian Kerr (#0211) -> +5000 CR, -30 Moral, -25 Sanity.");
            sb.append(ConsoleFormatter.alert("\n[TRANSAKSI RAHASIA]: KREDIT +5.000 DITRANSFER OLEH WAKIL GUBERNUR KERR KE REKENING PRIBADIMU.\n"));
            sb.append(ConsoleFormatter.alert("[MORALITY -30 | SANITY -25]: RASA BERSALAH MENUSUK BATANG OTAKMU. KAU MENGORBANKAN ORANG LAIN DEMI UANG.\n"));
        } else if (p.getSubjectId().equals("#0212")) { // Sarah Jenkins
            state.setSarahSaved(true);
            state.getPlayer().modifyMorality(20);
            state.getPlayer().modifySanity(5);
            state.log("APPROVE Ibu Sarah (#0212) -> +20 Moral, +5 Sanity.");
            sb.append(ConsoleFormatter.phosphor("\n[NURANI TERJAGA]: IBU SARAH BERBISIK LEMBUT: \"Terima kasih, Petugas... Tuhan memberkati kebaikanmu...\"\n"));
            sb.append(ConsoleFormatter.system("[MORALITY +20 | SANITY +5]: Tindakanmu mempertahankan sepercik kemanusiaan di dalam benteng.\n"));
        } else if (p.getLignificationPercentage() > 65) {
            state.getPlayer().modifyMorality(-5);
            state.getPlayer().modifySanity(-5);
            state.log("APPROVE " + p.getSubjectId() + " (>65% lig) -> -5 Moral, -5 Sanity.");
            sb.append(ConsoleFormatter.warning("\n[CATATAN MEDIS]: Subjek memiliki lignifikasi di atas 65%. Serum hanya memperpanjang penderitaan.\n"));
            sb.append(ConsoleFormatter.faint("[MORALITY -5 | SANITY -5]\n"));
        } else {
            state.getPlayer().modifyMorality(10);
            state.log("APPROVE " + p.getSubjectId() + " (" + p.getName() + ") -> +10 Moral.");
            sb.append(ConsoleFormatter.phosphor("\n[STATUS PASIEN]: DETAK JANTUNG BERANGSUR STABIL. PROSES LIGNIFIKASI BERHASIL DIHENTIKAN.\n"));
            sb.append(ConsoleFormatter.system("[MORALITY +10]: Satu nyawa berhasil diselamatkan sesuai protokol medis.\n"));
        }

        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "APPROVE";
    }

    @Override
    public String getDescription() {
        return "Suntikkan 1 dosis Xylo-Serum untuk menyembuhkan pasien (-1 kuota serum).";
    }

    @Override
    public String getUsage() {
        return "APPROVE [#ID / NAMA]";
    }
}
