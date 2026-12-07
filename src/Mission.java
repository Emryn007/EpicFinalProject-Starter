/**
 * Represents a quest with a health cost and an XP reward.
 * Each mission can be completed only once.
 */
public class Mission {

    private String title;
    private boolean completed;
    private int healthCost;
    private int xpReward;

    /**
     * Creates a mission with default costs and rewards.
     *
     * @param title mission name
     */
    public Mission(String title) {
        this(title, 20, 50);
    }

    /**
     * Creates a mission with specific costs and rewards.
     *
     * @param title mission name
     * @param healthCost health required to complete the quest
     * @param xpReward experience awarded on completion
     */
    public Mission(String title, int healthCost, int xpReward) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Mission title cannot be empty.");
        }

        if (healthCost < 0 || xpReward < 0) {
            throw new IllegalArgumentException(
                    "Mission costs and rewards cannot be negative.");
        }

        this.title = title.trim();
        this.healthCost = healthCost;
        this.xpReward = xpReward;
        completed = false;
    }

    /** Returns the mission title. */
    public String getTitle() {
        return title;
    }

    /** Returns whether the mission has been completed. */
    public boolean isCompleted() {
        return completed;
    }

    /** Returns the health cost of the mission. */
    public int getHealthCost() {
        return healthCost;
    }

    /** Returns the XP reward for completing the mission. */
    public int getXpReward() {
        return xpReward;
    }

    /**
     * Attempts the mission using the selected character.
     * Failed attempts leave health, XP, and completion unchanged.
     *
     * @param character character attempting the quest
     * @return a message describing the outcome
     */
    public String attemptMission(Character character) {
        if (character == null) {
            return "Choose a character before starting a mission.";
        }

        if (completed) {
            return "This mission is already completed. "
                    + "No additional rewards were awarded.";
        }

        // The character must retain at least one health point.
        if (character.getHealth() <= healthCost) {
            return "Not enough health. This mission requires more than "
                    + healthCost + " health.";
        }

        // Apply costs and rewards only after all checks pass.
        character.useSpecialAbility();
        character.takeDamage(healthCost);
        character.gainExperience(xpReward);
        completed = true;

        return "Mission completed: " + title
                + "\nHealth lost: " + healthCost
                + " | XP earned: " + xpReward
                + "\n" + character.getSummary();
    }

    /** Returns mission costs, rewards, and completion status. */
    public String getSummary() {
        return title
                + " | Health cost: " + healthCost
                + " | XP reward: " + xpReward
                + " | Status: "
                + (completed ? "Completed" : "Available");
    }
}