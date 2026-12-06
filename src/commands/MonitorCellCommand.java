package commands;

import characters.Patient;
import chapters.Chapter;
import core.GameState;
import core.Terminal;
import utils.ConsoleFormatter;
import utils.SanityEffects;

public class MonitorCellCommand implements TerminalCommand {
    @Override
    public CommandResult execute(GameState state, String[] args) {
        if (args.length < 1) {
            return new CommandResult(false, ConsoleFormatter.alert("SINTAKS ERROR: Harap sertakan ID Pasien atau Bilik. Contoh: MONITOR_CELL #0104"));
        }

        Chapter currentChapter = state.getCurrentChapter();
        if (currentChapter == null) {
            return new CommandResult(false, ConsoleFormatter.alert("TIDAK ADA CHAPTER AKTIF."));
        }

        String target = args[0];
        Patient p = currentChapter.findPatient(target);
        if (p == null) {
            return new CommandResult(false, ConsoleFormatter.alert("SUBJEK ATAU BILIK '" + target + "' TIDAK TERDETEKSI."));
        }

        if (p.getStatus() == Patient.PatientStatus.LEMONED || p.getStatus() == Patient.PatientStatus.TRANSFERRED) {
            return new CommandResult(true, ConsoleFormatter.faint("\n[INTERKOM MATI]: Bilik " + p.getIsolationChamber() + " sudah kosong."));
        }

        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("INTERKOM BILIK ISOLASI: " + p.getName().toUpperCase() + " (" + p.getSubjectId() + ")");
        System.out.println(ConsoleFormatter.faint("[DESISAN STATIS... MIKROFON BILIK " + p.getIsolationChamber().toUpperCase() + " AKTIF]\n"));
        System.out.println(ConsoleFormatter.color(p.getName().toUpperCase() + ":", ConsoleFormatter.BRIGHT_YELLOW));
        System.out.println(ConsoleFormatter.narrative("\"" + p.getDialogueAudio() + "\"\n"));

        ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.system("PILIH TOPIK OBROLAN DENGAN SUBJEK:"));
        System.out.println(ConsoleFormatter.narrative("  [1] Tanya kronologi bagaimana ia terpapar spora"));
        System.out.println(ConsoleFormatter.phosphor("  [2] Tenangkan & tunjukkan empati (+Moral, +Sanity)"));
        System.out.println(ConsoleFormatter.warning("  [3] Desak & interogasi keras sesuai Protokol (-Moral)"));
        System.out.println(ConsoleFormatter.faint("  [0] Tutup saluran interkom"));
        ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.CYAN);
        System.out.print(ConsoleFormatter.phosphor("Pilihan Dialog [0-3]: "));

        String choice = "0";
        Terminal term = state.getTerminal();
        if (args.length >= 2) {
            choice = args[1].trim();
        } else if (term != null) {
            String inp = term.readInput();
            if (inp != null) choice = inp.trim();
        }

        String firstName = p.getName().split(" ")[0].toUpperCase();
        StringBuilder sb = new StringBuilder();
        sb.append(ConsoleFormatter.phosphor("\n==================== [ TRANSKRIP OBROLAN INTERKOM ] ====================\n"));

        if (choice.equals("1")) {
            String q = "Gimana awalnya kamu bisa kena spora? Ceritakan pelan-pelan.";
            String ans = p.getReplyKronologi();
            p.addChat("JULIAN", "\"" + q + "\"");
            p.addChat(firstName, "\"" + ans + "\"");
            if (!p.isTalkedKronologi()) {
                p.setTalkedKronologi(true);
                state.log("Interkom " + p.getSubjectId() + ": Mendengar kronologi.");
            }
            sb.append(ConsoleFormatter.system("JULIAN (#04-K): ") + ConsoleFormatter.narrative("\"" + q + "\"\n\n"));
            sb.append(ConsoleFormatter.color(p.getName().toUpperCase() + ": ", ConsoleFormatter.BRIGHT_YELLOW) + ConsoleFormatter.narrative("\"" + ans + "\"\n"));
        } else if (choice.equals("2")) {
            String q = "Tarik napas dulu... saya dengerin kok. Tenang ya.";
            String ans = p.getReplyEmpati();
            p.addChat("JULIAN", "\"" + q + "\"");
            p.addChat(firstName, "\"" + ans + "\"");
            sb.append(ConsoleFormatter.system("JULIAN (#04-K): ") + ConsoleFormatter.narrative("\"" + q + "\"\n\n"));
            sb.append(ConsoleFormatter.color(p.getName().toUpperCase() + ": ", ConsoleFormatter.BRIGHT_YELLOW) + ConsoleFormatter.narrative("\"" + ans + "\"\n"));
            if (!p.isTalkedEmpati()) {
                p.setTalkedEmpati(true);
                state.getPlayer().modifyMorality(5);
                state.getPlayer().modifySanity(2);
                state.log("Empati ke " + p.getSubjectId() + " (+5 Moral, +2 Sanity).");
                sb.append(ConsoleFormatter.phosphor("\n[MORALITY +5 | SANITY +2]: Kemanusiaanmu sedikit meredam tekanan ruang isolasi.\n"));
            }
        } else if (choice.equals("3")) {
            String q = "Jangan muter-muter. Sensor di depan saya nggak bisa dibohongi—jujur aja sekarang.";
            String ans = p.getReplyInterogasi();
            p.addChat("JULIAN", "\"" + q + "\"");
            p.addChat(firstName, "\"" + ans + "\"");
            sb.append(ConsoleFormatter.system("JULIAN (#04-K): ") + ConsoleFormatter.narrative("\"" + q + "\"\n\n"));
            sb.append(ConsoleFormatter.color(p.getName().toUpperCase() + ": ", ConsoleFormatter.BRIGHT_YELLOW) + ConsoleFormatter.narrative("\"" + ans + "\"\n"));
            if (!p.isTalkedInterogasi()) {
                p.setTalkedInterogasi(true);
                state.getPlayer().modifyMorality(-4);
                if (p.revealFakeRecords()) {
                    state.log("KEJANGGALAN TERUNGKAP! Data " + p.getSubjectId() + " palsu! Asli: " + p.getLignificationPercentage() + "%.");
                    sb.append(ConsoleFormatter.alert("\n[KEJANGGALAN TERUNGKAP!]: Berkas dan angka awal pasien ini PALSU! Data asli kini terlihat.\n"));
                } else {
                    state.log("Interogasi keras " + p.getSubjectId() + " (-4 Moral).");
                }
                sb.append(ConsoleFormatter.warning("\n[MORALITY -4]: Sikap dinginmu menyingkap ketakutan terdalam subjek.\n"));
            }
        } else {
            sb.append(ConsoleFormatter.faint("[Saluran interkom ditutup oleh Operator #04-K]\n"));
        }

        sb.append(ConsoleFormatter.phosphor("========================================================================"));
        String output = SanityEffects.applyGlitch(sb.toString(), state.getPlayer().getSanity());
        return new CommandResult(true, output);
    }

    @Override
    public String getCommandName() {
        return "MONITOR_CELL";
    }

    @Override
    public String getDescription() {
        return "Obrol langsung melalui interkom bilik isolasi dengan pilihan dialog.";
    }

    @Override
    public String getUsage() {
        return "MONITOR_CELL [#ID / NAMA / BILIK]";
    }
}
