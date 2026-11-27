package characters;

/**
 * Abstract base class representing any persona or character in The Lemon Protocol.
 * Implements core encapsulation and polymorphism requirements.
 */
public abstract class Character {
    private String name;
    private String role;
    private String description;

    public Character(String name, String role, String description) {
        this.name = name;
        this.role = role;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Polymorphic method to display character details.
     */
    public abstract String getDisplayInfo();
}
