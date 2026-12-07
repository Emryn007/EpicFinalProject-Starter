/**
 * Parent class for game characters such as Warrior and Mage.
 * Stores shared character information and mission progress.
 */
public class Character {

    private String name;
    private int power;
    private int health;
    private int experience;

    /**
     * Creates a character with full health and no experience.
     *
     * @param name character's name
     * @param power strength used by the character's ability
     */
    public Character(String name, int power) {
        setName(name);
        setPower(power);
        health = 100;
        experience = 0;
    }

    /** Returns the character's name. */
    public String getName() {
        return name;
    }

    /** Returns the character's power. */
    public int getPower() {
        return power;
    }

    /** Returns current health, between 0 and 100. */
    public int getHealth() {
        return health;
    }

    /** Returns total experience earned from missions. */
    public int getExperience() {
        return experience;
    }

    /** Updates the name, rejecting null or blank input. */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Character name cannot be empty.");
        }
        this.name = name.trim();
    }

    /** Updates power, rejecting negative values. */
    public void setPower(int power) {
        if (power < 0) {
            throw new IllegalArgumentException(
                    "Power cannot be negative.");
        }
        this.power = power;
    }

    /**
     * Reduces health without allowing it to fall below zero.
     *
     * @param damage nonnegative amount of health to remove
     */
    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException(
                    "Damage cannot be negative.");
        }
        health = Math.max(0, health - damage);
    }

    /**
     * Adds experience earned from a completed mission.
     *
     * @param amount nonnegative XP reward
     */
    public void gainExperience(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Experience cannot be negative.");
        }
        experience += amount;
    }

    /** Returns character information and current progress. */
    public String getSummary() {
        return "Character: " + name
                + " | Power: " + power
                + " | Health: " + health
                + " | XP: " + experience;
    }

    /**
     * Performs a basic action.
     * Subclasses override this method with their own abilities.
     */
    public void useSpecialAbility() {
        System.out.println(
                getName() + " performs a basic action.");
    }
}