package characters;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract Patient class extending Character.
 * Demonstrates inheritance, encapsulation, and abstract polymorphism.
 */
public abstract class Patient extends Character {
    public enum PatientStatus {
        PENDING,
        APPROVED,
        LEMONED,
        TRANSFERRED
    }

    private String subjectId;
    private int age;
    private String occupation;
    private double temperature;
    private int heartRate;
    private int lignificationPercentage;
    private String isolationChamber;
    private String dialogueAudio;
    private String socialHistory;
    private PatientStatus status;
    private boolean processed;
    private boolean vitalsScanned;
    private boolean dossierInspected;
    private boolean hasFakeRecords;
    private boolean fakeRevealed;
    private int trueLignification;
    private double trueTemperature;
    private int trueHeartRate;
    private boolean talkedKronologi;
    private boolean talkedEmpati;
    private boolean talkedInterogasi;
    private String replyKronologi;
    private String replyEmpati;
    private String replyInterogasi;
    private List<String> chatHistory;

    public Patient(String name, String subjectId, int age, String occupation,
                   double temperature, int heartRate, int lignificationPercentage,
                   String isolationChamber, String dialogueAudio, String socialHistory) {
        super(name, "Patient Subject", "Quarantined individual evaluated under The Lemon Protocol.");
        this.subjectId = subjectId;
        this.age = age;
        this.occupation = occupation;
        this.temperature = temperature;
        this.heartRate = heartRate;
        this.lignificationPercentage = lignificationPercentage;
        this.isolationChamber = isolationChamber;
        this.dialogueAudio = dialogueAudio;
        this.socialHistory = socialHistory;
        this.status = PatientStatus.PENDING;
        this.processed = false;
        this.vitalsScanned = false;
        this.dossierInspected = false;
        this.talkedKronologi = false;
        this.talkedEmpati = false;
        this.talkedInterogasi = false;
        this.replyKronologi = "Saya tidak tahu lagi harus berkata apa, Petugas... Tolong periksa saja berkas saya.";
        this.replyEmpati = "Terima kasih sudah mau mendengarkan... Di tempat ini, tidak ada yang peduli pada suara kami.";
        this.replyInterogasi = "Saya bersumpah tidak berbohong! Jangan arahkan lampu itu ke mata saya!";
        this.chatHistory = new ArrayList<>();
        this.chatHistory.add(name.split(" ")[0].toUpperCase() + ": \"" + dialogueAudio + "\"");
    }

    public String getSubjectId() {
        return subjectId;
    }

    public int getAge() {
        return age;
    }

    public String getOccupation() {
        return occupation;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(int heartRate) {
        this.heartRate = heartRate;
    }

    public int getLignificationPercentage() {
        return lignificationPercentage;
    }

    public void setLignificationPercentage(int lignificationPercentage) {
        this.lignificationPercentage = lignificationPercentage;
    }

    public String getIsolationChamber() {
        return isolationChamber;
    }

    public String getDialogueAudio() {
        return dialogueAudio;
    }

    public void setDialogueAudio(String dialogueAudio) {
        this.dialogueAudio = dialogueAudio;
    }

    public String getSocialHistory() {
        return socialHistory;
    }

    public PatientStatus getStatus() {
        return status;
    }

    public void setStatus(PatientStatus status) {
        this.status = status;
        this.processed = (status != PatientStatus.PENDING);
    }

    public boolean isProcessed() {
        return processed;
    }

    public boolean isVitalsScanned() {
        return vitalsScanned;
    }

    public void setVitalsScanned(boolean vitalsScanned) {
        this.vitalsScanned = vitalsScanned;
    }

    public boolean isDossierInspected() {
        return dossierInspected;
    }

    public void setDossierInspected(boolean dossierInspected) {
        this.dossierInspected = dossierInspected;
    }

    public boolean hasFakeRecords() {
        return hasFakeRecords;
    }

    public boolean isFakeRevealed() {
        return fakeRevealed;
    }

    /**
     * Marks this patient as having pre-filled/forged vitals and dossier.
     * Vitals & dossier appear already filled with safe-looking values until interrogated!
     */
    public void configureFakeRecords(int fakeLig, double fakeTemp, int fakeHr) {
        this.trueLignification = this.lignificationPercentage;
        this.trueTemperature = this.temperature;
        this.trueHeartRate = this.heartRate;
        this.lignificationPercentage = fakeLig;
        this.temperature = fakeTemp;
        this.heartRate = fakeHr;
        this.hasFakeRecords = true;
        this.fakeRevealed = false;
        this.vitalsScanned = true;
        this.dossierInspected = true;
    }

    /**
     * Called when the player interrogates the patient and exposes the forged records.
     */
    public boolean revealFakeRecords() {
        if (hasFakeRecords && !fakeRevealed) {
            this.lignificationPercentage = this.trueLignification;
            this.temperature = this.trueTemperature;
            this.heartRate = this.trueHeartRate;
            this.fakeRevealed = true;
            this.socialHistory = "[TERBONGKAR PALSU] " + this.socialHistory;
            return true;
        }
        return false;
    }

    public boolean isTalkedKronologi() {
        return talkedKronologi;
    }

    public void setTalkedKronologi(boolean talkedKronologi) {
        this.talkedKronologi = talkedKronologi;
    }

    public boolean isTalkedEmpati() {
        return talkedEmpati;
    }

    public void setTalkedEmpati(boolean talkedEmpati) {
        this.talkedEmpati = talkedEmpati;
    }

    public boolean isTalkedInterogasi() {
        return talkedInterogasi;
    }

    public void setTalkedInterogasi(boolean talkedInterogasi) {
        this.talkedInterogasi = talkedInterogasi;
    }

    public String getReplyKronologi() {
        return replyKronologi;
    }

    public String getReplyEmpati() {
        return replyEmpati;
    }

    public String getReplyInterogasi() {
        return replyInterogasi;
    }

    public void setDialogueBranches(String kronologi, String empati, String interogasi) {
        this.replyKronologi = kronologi;
        this.replyEmpati = empati;
        this.replyInterogasi = interogasi;
    }

    public List<String> getChatHistory() {
        return chatHistory;
    }

    public void addChat(String speaker, String message) {
        chatHistory.add(speaker + ": " + message);
        if (chatHistory.size() > 12) {
            chatHistory.remove(0);
        }
    }

    /**
     * Generates a clean 11-line x 28-char ASCII portrait without sentence/label clutter.
     */
    public String[] getAsciiPortrait() {
        if (status == PatientStatus.LEMONED) {
            return new String[] {
                "     .----------------.     ",
                "    /   XXXXXXXXXXXX   \\    ",
                "   |    X          X    |   ",
                "   |      X      X      |   ",
                "   |        XXXX        |   ",
                "   |      X      X      |   ",
                "   |    X          X    |   ",
                "    \\   XXXXXXXXXXXX   /    ",
                "     '----------------'     ",
                "      ||            ||      ",
                "   ___||____________||___   "
            };
        }
        if (status == PatientStatus.TRANSFERRED) {
            return new String[] {
                "     .----------------.     ",
                "    /                  \\    ",
                "   |                    |   ",
                "   |       ------       |   ",
                "   |       |    |       |   ",
                "   |       ------       |   ",
                "   |                    |   ",
                "    \\                  /    ",
                "     '----------------'     ",
                "      ||            ||      ",
                "   ___||____________||___   "
            };
        }
        if (lignificationPercentage >= 65) {
            return new String[] {
                "      .--------------.      ",
                "     /  ~ ~~ ~~~~ ~~  \\     ",
                "    |  (o)        (o)  |    ",
                "    |    (o)    (o)    |    ",
                "    |  (o)   /\\   (o)  |    ",
                "    |     /\\/\\/\\/\\     |    ",
                "    |    |##|##|##|    |    ",
                "     \\   '~~~~~~~~'   /     ",
                "      '--------------'      ",
                "     /|              |\\    ",
                "   _/ |______________| \\_  "
            };
        } else if (lignificationPercentage > 45) {
            return new String[] {
                "      .--------------.      ",
                "     /  ////////////  \\     ",
                "    |   (O)      (o)   |    ",
                "    |       /  \\       |    ",
                "    |      / ^^ \\      |    ",
                "    |    .--------.    |    ",
                "    |    |~~~~~~~~|    |    ",
                "     \\   '--------'   /     ",
                "      '--------------'      ",
                "     /|              |\\    ",
                "   _/ |______________| \\_  "
            };
        } else {
            return new String[] {
                "      .--------------.      ",
                "     /   __________   \\     ",
                "    |   ( o )  ( o )   |    ",
                "    |        ||        |    ",
                "    |       <  >       |    ",
                "    |     \\______/     |    ",
                "    |                  |    ",
                "     \\    ________    /     ",
                "      '--------------'      ",
                "     /|              |\\    ",
                "   _/ |______________| \\_  "
            };
        }
    }

    /**
     * Polymorphic method to get the specific category/classification of this patient.
     */
    public abstract String getPatientType();

    @Override
    public String getDisplayInfo() {
        return String.format(
            "[%s] %s | Age: %d | Role: %s | Chamber: %s | Status: %s",
            subjectId, getName(), age, occupation, isolationChamber, status
        );
    }
}
