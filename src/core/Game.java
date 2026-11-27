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

    public Game() {
        this(false, new java.util.Scanner(System.in));
    }

    public Game(boolean isNewGamePlus) {
        this(isNewGamePlus, new java.util.Scanner(System.in));
    }

    public Game(boolean isNewGamePlus, java.util.Scanner scanner) {
        initGame(isNewGamePlus, scanner);
    }

    public void initGame(boolean isNewGamePlus, java.util.Scanner scanner) {
        this.terminal = new Terminal(scanner);
        this.player = new Player("Julian Mercer", "#04-K");
        if (isNewGamePlus) {
            // In NG+, Julian has established ties with the underground resistance/journalists (+2,500 CR clean fund)
            this.player.addCredits(2500);
        }
        this.state = new GameState(this.player, isNewGamePlus);
        this.commandProcessor = new CommandProcessor();
        this.actionPanel = new ActionPanel(this.terminal, this.state);

        // Load saved endings to maintain persistence
        Set<EndingType> savedEndings = SaveManager.loadUnlockedEndings();
        for (EndingType et : savedEndings) {
            state.addCompletedEnding(et);
        }

        // Add 5 narrative chapters in chronological order
        state.addChapter(new Chapter1January());
        state.addChapter(new Chapter2February());
        state.addChapter(new Chapter3March());
        state.addChapter(new Chapter4April());
        state.addChapter(new Chapter5May());
    }

    public void start() {
        terminal.displayBootSequence(player, state.isNewGamePlus());

        int lastChapterIndex = -1;

        while (!state.isGameOver()) {
            Chapter currentChapter = state.getCurrentChapter();
            if (currentChapter == null) {
                break;
            }

            // Display chapter intro once when arriving at a new chapter
            if (state.getCurrentChapterIndex() != lastChapterIndex) {
                lastChapterIndex = state.getCurrentChapterIndex();
                currentChapter.onChapterStart(state);
                terminal.displayChapterIntro(currentChapter, player);
            }

            // Display interactive action panel with focused patient selector & highlighted choices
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

            // Display input prompt and read player command
            terminal.displayPrompt(player, currentChapter);
            String input = terminal.readInput();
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
            if (result.getMessage() != null && !result.getMessage().isEmpty()) {
                System.out.println(result.getMessage());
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
                    ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.GREEN);
                    System.out.println(ConsoleFormatter.phosphor("\n[MEMUAT ARSIP DAN DAFTAR ISOLASI BULAN BERIKUTNYA...]\n"));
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
        }

        displayPostGameMenu();
    }

    private void displayPostGameMenu() {
        System.out.println();
        ConsoleFormatter.printDivider('=', 72, ConsoleFormatter.CYAN);
        System.out.println(ConsoleFormatter.system(">> SESI TERMINAL BERAKHIR <<"));
        boolean ngEligible = SaveManager.isNgPlusEligible() || state.hasUnlockedNgPlusTrueEndingPath();
        if (ngEligible) {
            System.out.println(ConsoleFormatter.alert("★ NEW GAME+ MODE TELAH TERBUKA! ★"));
            System.out.println(ConsoleFormatter.phosphor("Kau kini dapat memainkan siklus baru dengan membawa memori masa lalu untuk meraih TRUE ENDING: THE FIRST SPRING!"));
        }

        System.out.println(ConsoleFormatter.narrative("Pilihan:"));
        System.out.println(ConsoleFormatter.narrative("  1. Mainkan Lagi (Standard Run)"));
        if (ngEligible) {
            System.out.println(ConsoleFormatter.phosphor("  2. Mainkan Mode NEW GAME+ (True Ending Route)"));
        }
        System.out.println(ConsoleFormatter.narrative("  3. Keluar ke Desktop"));
        System.out.print(ConsoleFormatter.phosphor("\nPilihan Anda [1/2/3]: "));

        String choice = terminal.readInput();
        if (choice != null && choice.trim().equals("2") && ngEligible) {
            Game nextGame = new Game(true, terminal.getScanner());
            nextGame.start();
        } else if (choice != null && choice.trim().equals("1")) {
            Game nextGame = new Game(false, terminal.getScanner());
            nextGame.start();
        } else {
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
