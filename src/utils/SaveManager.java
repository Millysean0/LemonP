package utils;

import characters.Patient;
import characters.Player;
import chapters.Chapter;
import core.GameState;
import endings.EndingType;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Manages game state persistence for New Game+, unlocked endings,
 * and mid-game Save & Load system.
 */
public class SaveManager {
    private static final String SAVE_DIRECTORY = "saves";
    private static final String META_SAVE_FILE = SAVE_DIRECTORY + File.separator + "lemon_protocol_meta.dat";
    private static final String ACTIVE_SAVE_FILE = SAVE_DIRECTORY + File.separator + "active_game_save.dat";

    public static class SaveData implements Serializable {
        private static final long serialVersionUID = 1L;
        private boolean ngPlusUnlocked;
        private Set<String> unlockedEndingNames = new HashSet<>();
        private int totalPlaythroughs;

        public boolean isNgPlusUnlocked() {
            return ngPlusUnlocked;
        }

        public void setNgPlusUnlocked(boolean ngPlusUnlocked) {
            this.ngPlusUnlocked = ngPlusUnlocked;
        }

        public Set<String> getUnlockedEndingNames() {
            return unlockedEndingNames;
        }

        public void setUnlockedEndingNames(Set<String> unlockedEndingNames) {
            this.unlockedEndingNames = unlockedEndingNames;
        }

        public int getTotalPlaythroughs() {
            return totalPlaythroughs;
        }

        public void setTotalPlaythroughs(int totalPlaythroughs) {
            this.totalPlaythroughs = totalPlaythroughs;
        }
    }

    public static class ActiveGameState implements Serializable {
        private static final long serialVersionUID = 2L;
        private int chapterIndex;
        private String chapterTitle;
        private String monthYear;
        private int sanity;
        private int morality;
        private int credits;
        private int corruption;
        private int bribes;
        private int transfers;
        private int lemons;
        private int approves;
        private boolean hasStabilizer;
        private boolean warnedEvac;
        private boolean synthesizedVaccine;
        private boolean broadcastedTruth;
        private boolean isNgPlus;
        private boolean damianBribed;
        private boolean sarahSaved;
        private boolean stabilizerPurchased;
        private int remainingSerumQuota;
        private boolean aliceMessageRead;
        private List<String> patientStatuses = new ArrayList<>();
        private String timestamp;

        public String getSummary() {
            return String.format("Chapter %d: %s (%s) | Sanity: %d%% | Dana: %d CR | Disimpan: %s",
                chapterIndex, chapterTitle, monthYear, sanity, credits, timestamp);
        }
    }

    public static boolean hasActiveSave() {
        return new File(ACTIVE_SAVE_FILE).exists();
    }

    public static String getActiveSaveSummary() {
        if (!hasActiveSave()) return "Tidak ada data penyimpanan.";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ACTIVE_SAVE_FILE))) {
            ActiveGameState state = (ActiveGameState) ois.readObject();
            return state.getSummary();
        } catch (Exception e) {
            return "File save korup.";
        }
    }

    public static boolean saveActiveGame(GameState state) {
        try {
            Files.createDirectories(Paths.get(SAVE_DIRECTORY));
            ActiveGameState data = new ActiveGameState();
            Player player = state.getPlayer();
            Chapter ch = state.getCurrentChapter();

            data.chapterIndex = state.getCurrentChapterIndex();
            data.chapterTitle = ch != null ? ch.getTitle() : "Unknown";
            data.monthYear = ch != null ? ch.getMonthYear() : "Unknown";
            data.sanity = player.getSanity();
            data.morality = player.getMorality();
            data.credits = player.getCredits();
            data.corruption = player.getCorruptionLevel();
            data.bribes = player.getBribesAccepted();
            data.transfers = player.getTransfersDone();
            data.lemons = player.getLemonsExecuted();
            data.approves = player.getApprovesDone();
            data.hasStabilizer = player.hasStabilizerX();
            data.warnedEvac = player.isWarnedEvac();
            data.synthesizedVaccine = player.isSynthesizedVaccine();
            data.broadcastedTruth = player.isBroadcastedTruth();
            data.isNgPlus = state.isNewGamePlus();
            data.damianBribed = state.isDamianBribed();
            data.sarahSaved = state.isSarahSaved();
            data.stabilizerPurchased = state.isStabilizerPurchased();
            data.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            if (ch != null) {
                data.remainingSerumQuota = ch.getRemainingSerumQuota();
                data.aliceMessageRead = ch.isAliceMessageRead();
                for (Patient p : ch.getPatients()) {
                    data.patientStatuses.add(p.getStatus().name());
                }
            }

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACTIVE_SAVE_FILE))) {
                oos.writeObject(data);
                return true;
            }
        } catch (Exception e) {
            System.err.println("[WARN] Gagal menyimpan game: " + e.getMessage());
            return false;
        }
    }

    public static boolean loadActiveGame(GameState state) {
        if (!hasActiveSave()) return false;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ACTIVE_SAVE_FILE))) {
            ActiveGameState data = (ActiveGameState) ois.readObject();
            Player player = state.getPlayer();

            state.setCurrentChapterIndex(data.chapterIndex);
            for (int i = 0; i < data.chapterIndex && i < state.getChapters().size(); i++) {
                state.getChapters().get(i).setCompleted(true);
            }
            player.setSanity(data.sanity);
            player.setMorality(data.morality);
            player.setCredits(data.credits);
            player.setHasStabilizerX(data.hasStabilizer);
            player.setWarnedEvac(data.warnedEvac);
            player.setSynthesizedVaccine(data.synthesizedVaccine);
            player.setBroadcastedTruth(data.broadcastedTruth);
            state.setNewGamePlus(data.isNgPlus);
            state.setDamianBribed(data.damianBribed);
            state.setSarahSaved(data.sarahSaved);
            state.setStabilizerPurchased(data.stabilizerPurchased);

            Chapter ch = state.getCurrentChapter();
            if (ch != null) {
                ch.setRemainingSerumQuota(data.remainingSerumQuota);
                ch.setAliceMessageRead(data.aliceMessageRead);
                List<Patient> patients = ch.getPatients();
                for (int i = 0; i < patients.size() && i < data.patientStatuses.size(); i++) {
                    try {
                        patients.get(i).setStatus(Patient.PatientStatus.valueOf(data.patientStatuses.get(i)));
                    } catch (Exception ignored) {}
                }
            }
            return true;
        } catch (Exception e) {
            System.err.println("[WARN] Gagal memuat game: " + e.getMessage());
            return false;
        }
    }

    public static void deleteActiveSave() {
        File file = new File(ACTIVE_SAVE_FILE);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void saveGame(Set<EndingType> completedEndings, boolean isNgPlus) {
        try {
            Files.createDirectories(Paths.get(SAVE_DIRECTORY));
            SaveData data = loadData();
            if (data == null) {
                data = new SaveData();
            }

            for (EndingType type : completedEndings) {
                data.getUnlockedEndingNames().add(type.name());
            }

            if (data.getUnlockedEndingNames().contains(EndingType.ENDING_1_ASHES_OF_SALVATION.name()) &&
                data.getUnlockedEndingNames().contains(EndingType.ENDING_2_THE_HALF_HOLLOW.name())) {
                data.setNgPlusUnlocked(true);
            }

            data.setTotalPlaythroughs(data.getTotalPlaythroughs() + 1);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(META_SAVE_FILE))) {
                oos.writeObject(data);
            }
        } catch (Exception e) {
            System.err.println("[WARN] SaveManager could not write meta save file: " + e.getMessage());
        }
    }

    public static SaveData loadData() {
        File file = new File(META_SAVE_FILE);
        if (!file.exists()) {
            return new SaveData();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (SaveData) ois.readObject();
        } catch (Exception e) {
            return new SaveData();
        }
    }

    public static Set<EndingType> loadUnlockedEndings() {
        SaveData data = loadData();
        Set<EndingType> result = new HashSet<>();
        if (data != null && data.getUnlockedEndingNames() != null) {
            for (String name : data.getUnlockedEndingNames()) {
                try {
                    result.add(EndingType.valueOf(name));
                } catch (IllegalArgumentException ignored) {}
            }
        }
        return result;
    }

    public static boolean isNgPlusEligible() {
        SaveData data = loadData();
        return data != null && data.isNgPlusUnlocked();
    }
}
