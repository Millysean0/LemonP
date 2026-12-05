package core;

import characters.Patient;
import chapters.Chapter;
import utils.ConsoleFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interactive Notes & Medical Archive Menu.
 * Allows Julian to browse patient dossiers, Alice's letters, classified transmissions,
 * and pathology manuals using Arrow keys (Up/Down/Left/Right/Enter) and special keys.
 */
public class NotesMenu {
    private Terminal terminal;
    private GameState state;

    public NotesMenu(Terminal terminal, GameState state) {
        this.terminal = terminal;
        this.state = state;
    }

    public void openMenu() {
        ConsoleFormatter.animateTransition("MEMBUKA ARSIP CATATAN #04-K");
        int selectedCategory = 0;
        String[] categories = {
            "1. BERKAS REKAM MEDIS & KASUS PASIEN",
            "2. ARSIP SURAT & TRANSMISI PRIBADI ALICE",
            "3. TRANSMISI RAHASIA & INTEL GARNISUN",
            "4. BUKU PANDUAN PATOLOGI & PROTOKOL LEMON"
        };

        boolean inMenu = true;
        while (inMenu) {
            ConsoleFormatter.clearScreen();
            ConsoleFormatter.printHeader("MENU CATATAN & ARSIP DOKUMEN OPERATOR #04-K");
            System.out.println(ConsoleFormatter.narrative("Gunakan [W / S] atau [Panah Atas / Bawah] untuk navigasi. Tekan [Enter] untuk buka."));
            System.out.println(ConsoleFormatter.faint("Tekan [ESC / B / Q] untuk kembali ke meja triase.\n"));

            for (int i = 0; i < categories.length; i++) {
                if (i == selectedCategory) {
                    System.out.println(ConsoleFormatter.phosphor(String.format("  > [%s] <", categories[i])));
                } else {
                    System.out.println(ConsoleFormatter.faint(String.format("    %s", categories[i])));
                }
            }
            ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.GREEN);
            if (!terminal.hasRawNav()) {
                System.out.print(ConsoleFormatter.phosphor("PILIHAN NAVIGASI [W/S/1-4/Enter/B]: "));
            }

            String input = terminal.readNavKey();
            if (input == null) break;
            String raw = input.trim();
            String upper = raw.toUpperCase();

            if (isUp(raw)) {
                selectedCategory = (selectedCategory - 1 + categories.length) % categories.length;
            } else if (isDown(raw)) {
                selectedCategory = (selectedCategory + 1) % categories.length;
            } else if (upper.equals("B") || upper.equals("ESC") || upper.equals("BACK") || upper.equals("Q") || upper.equals("EXIT")) {
                inMenu = false;
            } else if (upper.equals("1")) {
                showPatientDossiers();
            } else if (upper.equals("2")) {
                showAliceLetters();
            } else if (upper.equals("3")) {
                showConfidentialComms();
            } else if (upper.equals("4")) {
                showMedicalHandbook();
            } else if (isSelect(raw) || upper.isEmpty()) {
                switch (selectedCategory) {
                    case 0 -> showPatientDossiers();
                    case 1 -> showAliceLetters();
                    case 2 -> showConfidentialComms();
                    case 3 -> showMedicalHandbook();
                }
            }
        }
        System.out.println(ConsoleFormatter.system("\n[MENUTUP CATATAN... KEMBALI KE PANEL TRIASE]\n"));
    }

    private void showPatientDossiers() {
        List<Patient> allPatients = new ArrayList<>();
        int currentCh = state.getCurrentChapterIndex();
        for (int i = 0; i <= currentCh && i < state.getChapters().size(); i++) {
            allPatients.addAll(state.getChapters().get(i).getPatients());
        }

        if (allPatients.isEmpty()) {
            System.out.println(ConsoleFormatter.warning("\nBelum ada catatan pasien yang terdaftar.\n"));
            return;
        }

        int selected = 0;
        boolean viewing = true;

        while (viewing) {
            ConsoleFormatter.clearScreen();
            ConsoleFormatter.printHeader("ARSIP REKAM MEDIS PASIEN");
            System.out.println(ConsoleFormatter.faint("Pilih pasien dengan [W / S / Panah], tekan [Enter] untuk detail, [B] kembali.\n"));

            for (int i = 0; i < allPatients.size(); i++) {
                Patient p = allPatients.get(i);
                String statusStr = switch (p.getStatus()) {
                    case PENDING -> ConsoleFormatter.warning("[MENUNGGU]");
                    case APPROVED -> ConsoleFormatter.phosphor("[TEROBATI]");
                    case LEMONED -> ConsoleFormatter.alert("[DIMUSNAHKAN]");
                    case TRANSFERRED -> ConsoleFormatter.color("[DITRANSFER]", ConsoleFormatter.YELLOW);
                };

                if (i == selected) {
                    System.out.println(ConsoleFormatter.phosphor(String.format("  > [%s] %-22s | Bilik: %-8s | Infeksi: %2d%% | %s",
                        p.getSubjectId(), p.getName(), p.getIsolationChamber(), p.getLignificationPercentage(), statusStr)));
                } else {
                    System.out.println(String.format("    [%s] %-22s | Bilik: %-8s | Infeksi: %2d%% | %s",
                        p.getSubjectId(), p.getName(), p.getIsolationChamber(), p.getLignificationPercentage(), statusStr));
                }
            }
            ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.GREEN);
            if (!terminal.hasRawNav()) {
                System.out.print(ConsoleFormatter.phosphor("PILIH PASIEN [W/S/Enter/B]: "));
            }

            String input = terminal.readNavKey();
            if (input == null) break;
            String raw = input.trim();
            String upper = raw.toUpperCase();

            if (isUp(raw)) {
                selected = (selected - 1 + allPatients.size()) % allPatients.size();
            } else if (isDown(raw)) {
                selected = (selected + 1) % allPatients.size();
            } else if (upper.equals("B") || upper.equals("BACK") || upper.equals("Q") || upper.equals("ESC")) {
                viewing = false;
            } else if (isSelect(raw) || upper.isEmpty() || raw.matches("\\d+")) {
                if (raw.matches("\\d+")) {
                    int idx = Integer.parseInt(raw) - 1;
                    if (idx >= 0 && idx < allPatients.size()) selected = idx;
                }
                displaySinglePatientDetail(allPatients.get(selected));
            }
        }
    }

    private void displaySinglePatientDetail(Patient p) {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("DETAIL BERKAS PASIEN: " + p.getSubjectId());
        System.out.println(ConsoleFormatter.system("NAMA SUBJEK        : " + p.getName()));
        System.out.println(ConsoleFormatter.narrative(String.format("USIA / PEKERJAAN   : %d Tahun / %s", p.getAge(), p.getOccupation())));
        System.out.println(ConsoleFormatter.narrative("BILIK ISOLASI      : " + p.getIsolationChamber()));
        System.out.println(ConsoleFormatter.narrative(String.format("BIOMETRIK          : Suhu: %.1f°C | Detak Jantung: %d bpm", p.getTemperature(), p.getHeartRate())));
        String ligColor = p.getLignificationPercentage() > 45 ? ConsoleFormatter.BRIGHT_RED : ConsoleFormatter.BRIGHT_GREEN;
        System.out.println(ConsoleFormatter.color(String.format("INDEKS LIGNIFIKASI : %d%% %s",
            p.getLignificationPercentage(),
            p.getLignificationPercentage() > 45 ? "[MELEBIHI BATAS PROTOKOL 45%]" : "[DI BAWAH AMBANG BATAS]"), ligColor));
        System.out.println(ConsoleFormatter.phosphor("------------------------------------------------------------------------"));
        System.out.println(ConsoleFormatter.system("CATATAN LATAR BELAKANG SOSIAL:"));
        System.out.println(ConsoleFormatter.narrative("\"" + p.getSocialHistory() + "\""));
        System.out.println(ConsoleFormatter.phosphor("------------------------------------------------------------------------"));
        System.out.println(ConsoleFormatter.system("TRANSKRIP REKAMAN AUDIO INTERKOM:"));
        System.out.println(ConsoleFormatter.color("\"" + p.getDialogueAudio() + "\"", ConsoleFormatter.WHITE));
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk kembali ke daftar rekam medis..."));
        terminal.readInput();
    }

    private void showAliceLetters() {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("ARSIP PESAN & SURAT DARI ALICE MERCER");
        int currentCh = state.getCurrentChapterIndex();

        for (int i = 0; i <= currentCh && i < state.getChapters().size(); i++) {
            Chapter ch = state.getChapters().get(i);
            String label = String.format("BULAN %d: %s (%s)", ch.getChapterNumber(), ch.getTitle(), ch.getMonthYear());
            ConsoleFormatter.printDivider('-', 72, ConsoleFormatter.CYAN);
            System.out.println(ConsoleFormatter.color(">> " + label, ConsoleFormatter.BRIGHT_YELLOW));
            ConsoleFormatter.printDivider('.', 72, ConsoleFormatter.GRAY);
            for (String line : ch.getAliceMessage().split("\n")) {
                System.out.println(ConsoleFormatter.narrative("  " + line));
            }
            System.out.println();
        }
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.CYAN);
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk kembali ke menu catatan..."));
        terminal.readInput();
    }

    private void showConfidentialComms() {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("ARSIP TRANSMISI RAHASIA & INTEL MILITER");
        int currentCh = state.getCurrentChapterIndex();

        for (int i = 0; i <= currentCh && i < state.getChapters().size(); i++) {
            Chapter ch = state.getChapters().get(i);
            System.out.println(ConsoleFormatter.alert(String.format("=== TRANSMISI BULAN %d: %s ===", ch.getChapterNumber(), ch.getTitle().toUpperCase())));
            System.out.println(ConsoleFormatter.warning(">> MEMORANDUM DIREKTUR MARCUS THORNE:"));
            System.out.println(ConsoleFormatter.narrative("   \"" + ch.getDirectorMessage() + "\""));
            System.out.println();
            for (String comm : ch.getIncomingComms()) {
                System.out.println(ConsoleFormatter.system(">> LOG INTERSEPSI:"));
                System.out.println(ConsoleFormatter.narrative("   " + comm));
                System.out.println();
            }
        }
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.RED);
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk kembali ke menu catatan..."));
        terminal.readInput();
    }

    private void showMedicalHandbook() {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printHeader("BUKU PANDUAN PATOLOGI 'TIMBER HEART' & PROTOKOL LEMON");
        System.out.println(ConsoleFormatter.system("PENERBIT : KEMENTERIAN KESEHATAN & VESPERA-BIOTECH // CLASSIFIED"));
        System.out.println(ConsoleFormatter.narrative(
            "\n1. ETIOLOGI & PATOGENESA:\n" +
            "   - Spora sintetis selulosa bermutasi di stratosfer akibat radiasi sinar UV ekstrem.\n" +
            "   - Inang utama: Miokardium (otot jantung) manusia.\n" +
            "   - Masa inkubasi: 48 jam hingga fase akhir lignifikasi.\n\n" +
            "2. AMBANG BATAS MEDIS (THRESHOLD 45%):\n" +
            "   - Di bawah 45% : Jaringan saraf masih responsif terhadap dosis Xylo-Serum tunggal.\n" +
            "   - Di atas 45%  : Serabut kayu telah menembus ventrikel dan batang otak.\n" +
            "                   Pemberian serum murni hanya memperlambat pembusukan tanpa memulihkan kesadaran.\n\n" +
            "3. DEFINISI PROTOKOL LEMON:\n" +
            "   - Mengacu pada istilah 'Lemon' (produk cacat produksi yang biaya perbaikannya melebihi nilai).\n" +
            "   - Petugas diwajibkan mengaktifkan pembakar plasma 1.200°C di bilik kedap suara.\n\n" +
            "4. RUMOR PASAR GELAP (VESPER-NULL):\n" +
            "   - Senyawa sintetis terlarang 'Stabilizer-X' dikabarkan mampu menghentikan lignifikasi otak\n" +
            "     pada subjek terinfeksi berat (di atas 70%), namun meninggalkan kerusakan fisik permanen.\n"
        ));
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
        System.out.print(ConsoleFormatter.phosphor("Tekan [Enter] untuk kembali ke menu catatan..."));
        terminal.readInput();
    }

    public static boolean isUp(String s) {
        if (s == null) return false;
        return s.equalsIgnoreCase("W") || s.equalsIgnoreCase("UP") || s.contains("\u001b[A") || s.contains("[A") || s.equals("k");
    }

    public static boolean isDown(String s) {
        if (s == null) return false;
        return s.equalsIgnoreCase("S") || s.equalsIgnoreCase("DOWN") || s.contains("\u001b[B") || s.contains("[B") || s.equals("j");
    }

    public static boolean isLeft(String s) {
        if (s == null) return false;
        return s.equalsIgnoreCase("LEFT") || s.contains("\u001b[D") || s.contains("[D") || s.equals("h") || s.equals("<") || s.equals(",");
    }

    public static boolean isRight(String s) {
        if (s == null) return false;
        return s.equalsIgnoreCase("RIGHT") || s.contains("\u001b[C") || s.contains("[C") || s.equals("l") || s.equals("\t") || s.equals(">") || s.equals(".");
    }

    public static boolean isSelect(String s) {
        if (s == null) return false;
        return s.equalsIgnoreCase("ENTER") || s.equalsIgnoreCase("SPACE") || s.equals("x") || s.equals("e");
    }
}
