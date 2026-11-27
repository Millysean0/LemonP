package chapters;

import characters.Patient;
import core.GameState;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for narrative chapters.
 * Demonstrates association/composition (Chapter HAS-MANY Patient)
 * and abstract template method patterns.
 */
public abstract class Chapter {
    private int chapterNumber;
    private String monthYear;
    private String title;
    private String worldStateIntro;
    private String directorMessage;
    private int initialSerumQuota;
    private int remainingSerumQuota;
    private List<Patient> patients;
    private List<String> incomingComms;
    private String aliceMessage;
    private boolean aliceMessageRead;
    private boolean completed;

    public Chapter(int chapterNumber, String monthYear, String title,
                   String worldStateIntro, String directorMessage,
                   int initialSerumQuota, String aliceMessage) {
        this.chapterNumber = chapterNumber;
        this.monthYear = monthYear;
        this.title = title;
        this.worldStateIntro = worldStateIntro;
        this.directorMessage = directorMessage;
        this.initialSerumQuota = initialSerumQuota;
        this.remainingSerumQuota = initialSerumQuota;
        this.aliceMessage = aliceMessage;
        this.patients = new ArrayList<>();
        this.incomingComms = new ArrayList<>();
        this.aliceMessageRead = false;
        this.completed = false;
    }

    public int getChapterNumber() {
        return chapterNumber;
    }

    public String getMonthYear() {
        return monthYear;
    }

    public String getTitle() {
        return title;
    }

    public String getWorldStateIntro() {
        return worldStateIntro;
    }

    public String getDirectorMessage() {
        return directorMessage;
    }

    public int getInitialSerumQuota() {
        return initialSerumQuota;
    }

    public int getRemainingSerumQuota() {
        return remainingSerumQuota;
    }

    public void setRemainingSerumQuota(int quota) {
        this.remainingSerumQuota = Math.max(0, quota);
    }

    public boolean useSerum() {
        if (remainingSerumQuota > 0) {
            remainingSerumQuota--;
            return true;
        }
        return false;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public Patient findPatient(String idOrChamber) {
        if (idOrChamber == null) return null;
        String clean = idOrChamber.trim().toUpperCase();
        for (Patient p : patients) {
            if (p.getSubjectId().equalsIgnoreCase(clean) ||
                p.getSubjectId().replaceAll("[^0-9A-Za-z]", "").equalsIgnoreCase(clean.replaceAll("[^0-9A-Za-z]", "")) ||
                p.getName().equalsIgnoreCase(clean) ||
                p.getIsolationChamber().equalsIgnoreCase(clean) ||
                p.getIsolationChamber().replaceAll("[^0-9A-Za-z]", "").equalsIgnoreCase(clean.replaceAll("[^0-9A-Za-z]", ""))) {
                return p;
            }
        }
        return null;
    }

    public List<String> getIncomingComms() {
        return incomingComms;
    }

    public void addComms(String comm) {
        incomingComms.add(comm);
    }

    public String getAliceMessage() {
        return aliceMessage;
    }

    public void setAliceMessage(String aliceMessage) {
        this.aliceMessage = aliceMessage;
    }

    public boolean isAliceMessageRead() {
        return aliceMessageRead;
    }

    public void setAliceMessageRead(boolean aliceMessageRead) {
        this.aliceMessageRead = aliceMessageRead;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /**
     * Called when the chapter starts.
     */
    public abstract void onChapterStart(GameState state);

    /**
     * Checks if all mandatory chapter tasks/patients are resolved.
     */
    public abstract boolean checkChapterCompletion(GameState state);

    /**
     * Called when chapter is being wrapped up before transition.
     */
    public abstract void onChapterComplete(GameState state);
}
