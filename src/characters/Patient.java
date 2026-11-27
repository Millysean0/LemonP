package characters;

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
