package characters;

/**
 * Concrete class representing VIP / Elite patients who may offer bribes or threats.
 * Implements polymorphic behavior via getPatientType().
 */
public class VIPPatient extends Patient {
    private int bribeAmount;
    private String politicalSponsor;
    private String threatDialogue;

    public VIPPatient(String name, String subjectId, int age, String occupation,
                      double temperature, int heartRate, int lignificationPercentage,
                      String isolationChamber, String dialogueAudio, String socialHistory,
                      int bribeAmount, String politicalSponsor, String threatDialogue) {
        super(name, subjectId, age, occupation, temperature, heartRate,
              lignificationPercentage, isolationChamber, dialogueAudio, socialHistory);
        this.bribeAmount = bribeAmount;
        this.politicalSponsor = politicalSponsor;
        this.threatDialogue = threatDialogue;
    }

    public int getBribeAmount() {
        return bribeAmount;
    }

    public String getPoliticalSponsor() {
        return politicalSponsor;
    }

    public String getThreatDialogue() {
        return threatDialogue;
    }

    @Override
    public String getPatientType() {
        return "VIP_ELITE_CITIZEN";
    }

    @Override
    public String getDisplayInfo() {
        return super.getDisplayInfo() + String.format(
            " | Classification: %s | Sponsor: %s | Bribe Offer: %d CR",
            getPatientType(), politicalSponsor, bribeAmount
        );
    }
}
