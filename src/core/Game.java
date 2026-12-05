package core;

import characters.Player;
import chapters.*;
import endings.Ending;
import endings.EndingType;
import utils.ConsoleFormatter;
import utils.SaveManager;
import java.util.Set;

/**
 * Main game orchestrator class.
 * Demonstrates high-level OOP association, lifecycle loop, and state coordination.
 */
public class Game {
    private Terminal terminal;
    private Player player;
    private GameState state;
    private CommandProcessor commandProcessor;
    private ActionPanel actionPanel;
    private boolean isLoadedGame;

    public Game() {
        this(false, false, new java.util.Scanner(System.in));
    }

    public Game(boolean isNewGamePlus) {
        this(isNewGamePlus, false, new java.util.Scanner(System.in));
    }

    public Game(boolean isNewGamePlus, java.util.Scanner scanner) {
        this(isNewGamePlus, false, scanner);
    }

    public Game(boolean isNewGamePlus, boolean loadSave, java.util.Scanner scanner) {
        this.isLoadedGame = loadSave;
        initGame(isNewGamePlus, loadSave, scanner);
    }

    public void initGame(boolean isNewGamePlus, boolean loadSave, java.util.Scanner scanner) {
        this.terminal = new Terminal(scanner);
        this.player = new Player("Julian Mercer", "#04-K");
        if (isNewGamePlus) {
            // In NG+, Julian has established ties with the underground resistance/journalists (+2,500 CR clean fund)
            this.player.addCredits(2500);
        }
        this.state = new GameState(this.player, isNewGamePlus);
        this.state.setTerminal(this.terminal);
        this.commandProcessor = new CommandProcessor();
        this.actionPanel = new ActionPanel(this.terminal, this.state);

        // Load saved endings to maintain persistence
        Set<EndingType> savedEndings = SaveManager.loadUnlockedEndings();
        for (EndingType et : savedEndings) {
            state.addCompletedEnding(et);
        }

        // Add Prologue + 5 narrative chapters in chronological order
        state.addChapter(new Chapter0Prologue());
        state.addChapter(new Chapter1January());
        state.addChapter(new Chapter2February());
        state.addChapter(new Chapter3March());
        state.addChapter(new Chapter4April());
        state.addChapter(new Chapter5May());

        // Restore active save state if requested
        if (loadSave) {
            SaveManager.loadActiveGame(this.state);
        }
    }

    public void start() {
        int lastChapterIndex = -1;

        if (!isLoadedGame) {
            ConsoleFormatter.clearScreen();
            terminal.displayBootSequence(player, state.isNewGamePlus());
            System.out.print(ConsoleFormatter.phosphor("\nTekan [Enter] untuk membuka terminal triase Sektor 04..."));
            terminal.readInput();
            ConsoleFormatter.clearScreen();
        } else {
            lastChapterIndex = state.getCurrentChapterIndex();
            ConsoleFormatter.clearScreen();
            System.out.println(ConsoleFormatter.phosphor(ConsoleFormatter.getBootBanner()));
            System.out.println(ConsoleFormatter.system("[MEMUAT DATA PENYIMPANAN AKTIF...]"));
            System.out.println(ConsoleFormatter.phosphor("OPERATOR : " + player.getOperatorId() + " (" + player.getName() + ")"));
            Chapter cur = state.getCurrentChapter();
            if (cur != null) {
                System.out.println(ConsoleFormatter.narrative("POSISI   : " + cur.getTitle() + " (" + cur.getMonthYear() + ")"));
            }
            System.out.println(ConsoleFormatter.phosphor(String.format("STATUS   : SANITY %d%% | DANA %d CR | KUOTA SERUM %d DOSIS",
                player.getSanity(), player.getCredits(), cur != null ? cur.getRemainingSerumQuota() : 0)));
            System.out.println(ConsoleFormatter.system("[PROGRESS BERHASIL DIMUAT LENGKAP]"));
            System.out.print(ConsoleFormatter.phosphor("\nTekan [Enter] untuk melanjutkan tugas di bilik triase..."));
            terminal.readInput();
            ConsoleFormatter.clearScreen();
        }

        while (!state.isGameOver()) {
            Chapter currentChapter = state.getCurrentChapter();
            if (currentChapter == null) {
                break;
            }

            // Display chapter intro once when arriving at a new chapter
            if (state.getCurrentChapterIndex() != lastChapterIndex) {
                lastChapterIndex = state.getCurrentChapterIndex();
                currentChapter.onChapterStart(state);
                ConsoleFormatter.animateTransition("MEMBUKA BERKAS CHAPTER " + currentChapter.getChapterNumber());
                ConsoleFormatter.clearScreen();

                if (currentChapter instanceof Chapter0Prologue ch0) {
                    ch0.playPrologueInterview(terminal, player);
                } else {
                    String[] spkPortrait = currentChapter.getChapterNumber() == 5
                        ? ActionPanel.PORTRAIT_VANE
                        : ActionPanel.PORTRAIT_THORNE;
                    String spkName = currentChapter.getChapterNumber() == 5
                        ? "KOMANDAN VANE"
                        : "DIREKTUR THORNE";
                    ActionPanel.promptStoryChoice(
                        terminal,
                        player,
                        String.format("CHAPTER %d: %s (%s)", currentChapter.getChapterNumber(), currentChapter.getTitle().toUpperCase(), currentChapter.getMonthYear()),
                        spkName,
                        "[MEMORANDUM]",
                        spkPortrait,
                        spkName + ": \"" + currentChapter.getDirectorMessage() + "\"",
                        currentChapter.getWorldStateIntro() + "\n" +
                        String.format("KUOTA SERUM BULAN INI: %02d DOSIS | GAJI OPERATOR MASUK: +1.200 CR", currentChapter.getRemainingSerumQuota()),
                        java.util.Collections.singletonList("Buka bilik isolasi & mulai tugas triase bulan ini")
                    );
                }
                ConsoleFormatter.clearScreen();
            }

            // Clear screen and display interactive action panel with focused patient selector & highlighted choices
            ConsoleFormatter.clearScreen();
            actionPanel.displayPanel(state);

            // Check if Sanity hit 0
            if (player.getSanity() <= 0) {
                if (currentChapter instanceof Chapter5May ch5) {
                    ch5.evaluateChapter5Endings(state);
                } else {
                    state.triggerEnding(new Ending(
                        EndingType.ENDING_5_OPEN_THE_GATES,
                        "Julian Mercer kehilangan seluruh akal sehatnya akibat trauma dan rasa bersalah yang terakumulasi.\n" +
                        "Semua pintu bilik isolasi terbuka. Julian berjalan pasrah memeluk monster-monster kayu yang menerobos masuk.",
                        "Kehancuran kewarasan total; kematian di tangan The Hollow menjadi akhir tragis dari penugasan #04-K."
                    ));
                }
                break;
            }

            // Read navigation key immediately (no bottom input box when raw navigation is active)
            if (!terminal.hasRawNav()) {
                terminal.displayPrompt(player, currentChapter);
            }
            String input = terminal.readNavKey();
            if (input == null) {
                break; // EOF or stream closed
            }

            // Resolve action via ActionPanel (Arrow keys, hotkeys V/I/O/A/L/T/N/X, or typed commands)
            String resolvedCmd = actionPanel.resolveCommand(state, input);
            if (resolvedCmd == null || resolvedCmd.trim().isEmpty()) {
                continue;
            }

            // Process command through CommandProcessor
            var result = commandProcessor.processInput(state, resolvedCmd);
            String upperCmd = resolvedCmd.trim().toUpperCase();
            boolean inPlaceUpdate = upperCmd.startsWith("SCAN_VITALS ")
                || upperCmd.startsWith("INSPECT ")
                || upperCmd.startsWith("MONITOR_CELL ");

            if (!inPlaceUpdate && result.getMessage() != null && !result.getMessage().isEmpty()) {
                ConsoleFormatter.clearScreen();
                System.out.println(result.getMessage());
                if (!state.isGameOver() && !state.isChapterTransitionPending()) {
                    System.out.print(ConsoleFormatter.phosphor("\nTekan [Enter] untuk kembali ke meja triase..."));
                    terminal.readInput();
                }
            }

            // Check if Chapter 5 climax triggers an ending
            if (currentChapter instanceof Chapter5May ch5) {
                ch5.evaluateChapter5Endings(state);
                if (state.isGameOver()) {
                    break;
                }
            }

            // Check if player executed NEXT to transition chapter
            if (state.isChapterTransitionPending()) {
                state.setChapterTransitionPending(false);
                currentChapter.onChapterComplete(state);
                int nextIndex = state.getCurrentChapterIndex() + 1;
                if (nextIndex < state.getChapters().size()) {
                    state.setCurrentChapterIndex(nextIndex);
                } else {
                    // All chapters finished, evaluate ending
                    if (!state.isGameOver()) {
                        if (currentChapter instanceof Chapter5May ch5) {
                            ch5.evaluateChapter5Endings(state);
                        }
                    }
                }
            }
        }

        // Post-game closure
        if (state.getCurrentEnding() != null) {
            terminal.displayEnding(state.getCurrentEnding(), player);
            SaveManager.saveGame(state.getCompletedEndings(), state.isNewGamePlus());
            System.out.print(ConsoleFormatter.phosphor("\nTekan [Enter] untuk membuka menu pasca-permainan..."));
            terminal.readInput();
        }

        displayPostGameMenu();
    }

    private void displayPostGameMenu() {
        ConsoleFormatter.clearScreen();
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.system(">> SESI TERMINAL BERAKHIR <<"));
        boolean ngEligible = SaveManager.isNgPlusEligible() || state.hasUnlockedNgPlusTrueEndingPath();
        if (ngEligible) {
            System.out.println(ConsoleFormatter.alert("* NEW GAME+ MODE TELAH TERBUKA! *"));
            System.out.println(ConsoleFormatter.phosphor("Kau kini dapat memainkan siklus baru dengan membawa memori masa lalu untuk meraih TRUE ENDING: THE FIRST SPRING!"));
            System.out.println(ConsoleFormatter.narrative("Pilihan:"));
            System.out.println(ConsoleFormatter.narrative("  1. Mainkan Lagi (Standard Run)"));
            System.out.println(ConsoleFormatter.phosphor("  2. Mainkan Mode NEW GAME+ (True Ending Route)"));
            System.out.println(ConsoleFormatter.narrative("  3. Keluar ke Desktop"));
            System.out.print(ConsoleFormatter.phosphor("\nPilihan Anda [1-3]: "));
        } else {
            System.out.println(ConsoleFormatter.narrative("Pilihan:"));
            System.out.println(ConsoleFormatter.narrative("  1. Mainkan Lagi (Standard Run)"));
            System.out.println(ConsoleFormatter.narrative("  2. Keluar ke Desktop"));
            System.out.print(ConsoleFormatter.phosphor("\nPilihan Anda [1-2]: "));
        }

        String choice = terminal.readInput();
        if (choice != null && choice.trim().equals("2") && ngEligible) {
            ConsoleFormatter.clearScreen();
            Game nextGame = new Game(true, false, terminal.getScanner());
            nextGame.start();
        } else if (choice != null && choice.trim().equals("1")) {
            ConsoleFormatter.clearScreen();
            Game nextGame = new Game(false, false, terminal.getScanner());
            nextGame.start();
        } else {
            ConsoleFormatter.clearScreen();
            System.out.println(ConsoleFormatter.system("\n[SHUTTING DOWN SYSTEM... GOODBYE, OPERATOR MERCER.]\n"));
        }
    }

    public Terminal getTerminal() {
        return terminal;
    }

    public Player getPlayer() {
        return player;
    }

    public GameState getState() {
        return state;
    }

    public CommandProcessor getCommandProcessor() {
        return commandProcessor;
    }

    public ActionPanel getActionPanel() {
        return actionPanel;
    }
}
