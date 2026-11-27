package endings;

/**
 * Class representing an ending sequence with narrative epilogue and closure statistics.
 */
public class Ending {
    private EndingType type;
    private String narrativeEpilogue;
    private String philosophicalMeaning;

    public Ending(EndingType type, String narrativeEpilogue, String philosophicalMeaning) {
        this.type = type;
        this.narrativeEpilogue = narrativeEpilogue;
        this.philosophicalMeaning = philosophicalMeaning;
    }

    public EndingType getType() {
        return type;
    }

    public String getNarrativeEpilogue() {
        return narrativeEpilogue;
    }

    public String getPhilosophicalMeaning() {
        return philosophicalMeaning;
    }
}
