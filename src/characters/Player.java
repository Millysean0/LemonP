package characters;

/**
 * Player class representing Julian Mercer (#04-K).
 * Encapsulates the protagonist's stats, moral compass, and inventory flags.
 */
public class Player extends Character {
    private String operatorId;
    private int sanity;
    private int morality;
    private int credits;
    private int corruptionLevel;
    private int bribesAccepted;
    private int transfersDone;
    private int lemonsExecuted;
    private int approvesDone;
    private boolean hasStabilizerX;
    private boolean warnedEvac;
    private boolean synthesizedVaccine;
    private boolean broadcastedTruth;

    public Player(String name, String operatorId) {
        super(name, "Triage Medical Officer", "Former cellular pathologist assigned to Sector 04 Triage Terminal.");
        this.operatorId = operatorId;
        this.sanity = 100;
        this.morality = 0;
        this.credits = 1200;
        this.corruptionLevel = 0;
        this.bribesAccepted = 0;
        this.transfersDone = 0;
        this.lemonsExecuted = 0;
        this.approvesDone = 0;
        this.hasStabilizerX = false;
        this.warnedEvac = false;
        this.synthesizedVaccine = false;
        this.broadcastedTruth = false;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public int getSanity() {
        return sanity;
    }

    public void setSanity(int sanity) {
        this.sanity = Math.max(0, Math.min(100, sanity));
    }

    public void modifySanity(int delta) {
        setSanity(this.sanity + delta);
    }

    public String getSanityLabel() {
        if (sanity >= 75) return "STABIL";
        if (sanity >= 50) return "TERGUNCANG";
        if (sanity >= 25) return "HALUSINASI";
        if (sanity > 0) return "KRITIS";
        return "HANCUR";
    }

    public int getMorality() {
        return morality;
    }

    public void setMorality(int morality) {
        this.morality = Math.max(-100, Math.min(100, morality));
    }

    /**
     * Adjusts morality (-100..+100) and couples extreme moral choices to Sanity.
     */
    public void modifyMorality(int delta) {
        setMorality(this.morality + delta);
        if (delta <= -10) {
            modifySanity(-3);
        } else if (delta >= 10) {
            modifySanity(2);
        }
    }

    public String getMoralityLabel() {
        if (morality >= 40) return "NURANI MURNI";
        if (morality >= 15) return "EMPATIK";
        if (morality > -15) return "PRAGMATIS";
        if (morality > -40) return "DINGIN";
        return "KORUP / KEJAM";
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = Math.max(0, credits);
    }

    public void addCredits(int amount) {
        this.credits += amount;
    }

    public boolean deductCredits(int amount) {
        if (this.credits >= amount) {
            this.credits -= amount;
            return true;
        }
        return false;
    }

    public int getCorruptionLevel() {
        return corruptionLevel;
    }

    public void increaseCorruption(int amount) {
        this.corruptionLevel += amount;
    }

    public int getBribesAccepted() {
        return bribesAccepted;
    }

    public void incrementBribesAccepted() {
        this.bribesAccepted++;
        this.corruptionLevel += 2;
    }

    public int getTransfersDone() {
        return transfersDone;
    }

    public void incrementTransfersDone() {
        this.transfersDone++;
        this.corruptionLevel += 3;
    }

    public int getLemonsExecuted() {
        return lemonsExecuted;
    }

    public void incrementLemonsExecuted() {
        this.lemonsExecuted++;
    }

    public int getApprovesDone() {
        return approvesDone;
    }

    public void incrementApprovesDone() {
        this.approvesDone++;
    }

    public boolean hasStabilizerX() {
        return hasStabilizerX;
    }

    public void setHasStabilizerX(boolean hasStabilizerX) {
        this.hasStabilizerX = hasStabilizerX;
    }

    public boolean isWarnedEvac() {
        return warnedEvac;
    }

    public void setWarnedEvac(boolean warnedEvac) {
        this.warnedEvac = warnedEvac;
    }

    public boolean isSynthesizedVaccine() {
        return synthesizedVaccine;
    }

    public void setSynthesizedVaccine(boolean synthesizedVaccine) {
        this.synthesizedVaccine = synthesizedVaccine;
    }

    public boolean isBroadcastedTruth() {
        return broadcastedTruth;
    }

    public void setBroadcastedTruth(boolean broadcastedTruth) {
        this.broadcastedTruth = broadcastedTruth;
    }

    @Override
    public String getDisplayInfo() {
        return String.format(
            "OPERATOR: %s (%s) | SANITY: %d%% | CREDITS: %d CR | CORRUPTION: %d",
            operatorId, getName(), sanity, credits, corruptionLevel
        );
    }
}
