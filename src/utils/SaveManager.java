package utils;

import endings.EndingType;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

/**
 * Manages game state persistence for New Game+ and unlocked endings.
 * Stores data in a local file (ignored by .gitignore).
 */
public class SaveManager {
    private static final String SAVE_DIRECTORY = "saves";
    private static final String SAVE_FILE = SAVE_DIRECTORY + File.separator + "lemon_protocol_save.dat";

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

            // If player finished Ending 1 and Ending 2, unlock NG+
            if (data.getUnlockedEndingNames().contains(EndingType.ENDING_1_ASHES_OF_SALVATION.name()) &&
                data.getUnlockedEndingNames().contains(EndingType.ENDING_2_THE_HALF_HOLLOW.name())) {
                data.setNgPlusUnlocked(true);
            }

            data.setTotalPlaythroughs(data.getTotalPlaythroughs() + 1);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
                oos.writeObject(data);
            }
        } catch (Exception e) {
            System.err.println("[WARN] SaveManager could not write save file: " + e.getMessage());
        }
    }

    public static SaveData loadData() {
        File file = new File(SAVE_FILE);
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
