package strangerquiz;

/**
 * Difficulty levels available in the quiz.
 * Each level carries a multiplier used by the ScoreManager.
 */
public enum DifficultyLevel {
    EASY("Flashlight Mode", 1),
    MEDIUM("Hawkins Lab", 2),
    HARD("The Upside Down", 3);

    private final String label;
    private final int multiplier;

    DifficultyLevel(String label, int multiplier) {
        this.label = label;
        this.multiplier = multiplier;
    }

    public String getLabel()      { return label; }
    public int getMultiplier()    { return multiplier; }
}
