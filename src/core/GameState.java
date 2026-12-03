package core;

import characters.Player;
import chapters.Chapter;
import endings.Ending;
import endings.EndingType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Encapsulates the entire state of the game, including player stats,
 * current chapter progression, NG+ flags, and unlocked endings.
 */
public class GameState {
    private Player player;
    private List<Chapter> chapters;
    private int currentChapterIndex;
    private boolean newGamePlus;
    private Set<EndingType> completedEndings;
    private Ending currentEnding;
    private boolean gameOver;
    private boolean chapterTransitionPending;
    private List<String> systemLogs;

    // Special flags for tracking storyline nuances
    private boolean damianBribed;
    private boolean sarahSaved;
    private boolean stabilizerPurchased;
    private boolean radioDistressHandled;
    private transient Terminal terminal;

    public GameState(Player player, boolean newGamePlus) {
        this.player = player;
        this.newGamePlus = newGamePlus;
        this.chapters = new ArrayList<>();
        this.currentChapterIndex = 0;
        this.completedEndings = new HashSet<>();
        this.currentEnding = null;
        this.gameOver = false;
        this.chapterTransitionPending = false;
        this.systemLogs = new ArrayList<>();
        this.damianBribed = false;
        this.sarahSaved = false;
        this.stabilizerPurchased = false;
        this.radioDistressHandled = false;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Chapter> getChapters() {
        return chapters;
    }

    public void addChapter(Chapter chapter) {
        chapters.add(chapter);
    }

    public int getCurrentChapterIndex() {
        return currentChapterIndex;
    }

    public void setCurrentChapterIndex(int currentChapterIndex) {
        this.currentChapterIndex = currentChapterIndex;
    }

    public Chapter getCurrentChapter() {
        if (currentChapterIndex >= 0 && currentChapterIndex < chapters.size()) {
            return chapters.get(currentChapterIndex);
        }
        return null;
    }

    public boolean isNewGamePlus() {
        return newGamePlus;
    }

    public void setNewGamePlus(boolean newGamePlus) {
        this.newGamePlus = newGamePlus;
    }

    public Set<EndingType> getCompletedEndings() {
        return completedEndings;
    }

    public void addCompletedEnding(EndingType type) {
        completedEndings.add(type);
    }

    public Ending getCurrentEnding() {
        return currentEnding;
    }

    public void triggerEnding(Ending ending) {
        this.currentEnding = ending;
        this.gameOver = true;
        if (ending != null && ending.getType() != null) {
            completedEndings.add(ending.getType());
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isChapterTransitionPending() {
        return chapterTransitionPending;
    }

    public void setChapterTransitionPending(boolean chapterTransitionPending) {
        this.chapterTransitionPending = chapterTransitionPending;
    }

    public List<String> getSystemLogs() {
        return systemLogs;
    }

    public void log(String entry) {
        systemLogs.add(entry);
        if (systemLogs.size() > 30) {
            systemLogs.remove(0);
        }
    }

    public Terminal getTerminal() {
        return terminal;
    }

    public void setTerminal(Terminal terminal) {
        this.terminal = terminal;
    }

    public boolean isDamianBribed() {
        return damianBribed;
    }

    public void setDamianBribed(boolean damianBribed) {
        this.damianBribed = damianBribed;
    }

    public boolean isSarahSaved() {
        return sarahSaved;
    }

    public void setSarahSaved(boolean sarahSaved) {
        this.sarahSaved = sarahSaved;
    }

    public boolean isStabilizerPurchased() {
        return stabilizerPurchased;
    }

    public void setStabilizerPurchased(boolean stabilizerPurchased) {
        this.stabilizerPurchased = stabilizerPurchased;
    }

    public boolean isRadioDistressHandled() {
        return radioDistressHandled;
    }

    public void setRadioDistressHandled(boolean radioDistressHandled) {
        this.radioDistressHandled = radioDistressHandled;
    }

    /**
     * Checks if NG+ prerequisites for True Ending are unlocked (Endings 1 and 2 completed).
     */
    public boolean hasUnlockedNgPlusTrueEndingPath() {
        return completedEndings.contains(EndingType.ENDING_1_ASHES_OF_SALVATION) &&
               completedEndings.contains(EndingType.ENDING_2_THE_HALF_HOLLOW);
    }
}
