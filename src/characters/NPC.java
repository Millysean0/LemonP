package characters;

/**
 * Concrete class representing Non-Player Characters (Thorne, Vane, Vance, Alice, etc.).
 */
public class NPC extends Character {
    private String department;
    private String affiliation;

    public NPC(String name, String role, String description, String department, String affiliation) {
        super(name, role, description);
        this.department = department;
        this.affiliation = affiliation;
    }

    public String getDepartment() {
        return department;
    }

    public String getAffiliation() {
        return affiliation;
    }

    @Override
    public String getDisplayInfo() {
        return String.format("[%s] %s (%s) - Affiliation: %s", department, getName(), getRole(), affiliation);
    }
}
