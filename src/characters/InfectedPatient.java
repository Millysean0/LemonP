package characters;

/**
 * Concrete class representing standard infected civilians.
 * Implements polymorphic behavior via getPatientType().
 */
public class InfectedPatient extends Patient {
    private String infectionSource;

    public InfectedPatient(String name, String subjectId, int age, String occupation,
                           double temperature, int heartRate, int lignificationPercentage,
                           String isolationChamber, String dialogueAudio, String socialHistory,
                           String infectionSource) {
        super(name, subjectId, age, occupation, temperature, heartRate,
              lignificationPercentage, isolationChamber, dialogueAudio, socialHistory);
        this.infectionSource = infectionSource;
    }

    public String getInfectionSource() {
        return infectionSource;
    }

    @Override
    public String getPatientType() {
        return "STANDARD_INFECTED_CIVILIAN";
    }

    @Override
    public String getDisplayInfo() {
        return super.getDisplayInfo() + String.format(" | Classification: %s | Source: %s", getPatientType(), infectionSource);
    }
}
