package strangerquiz;

/**
 * Calculates and tracks score using the difficulty multiplier.
 */
public class ScoreManager {
    private int score;

    public ScoreManager() { this.score = 0; }

    public void addPoints(DifficultyLevel level) {
        // Base 10 points per question, multiplied by difficulty
        score += 10 * level.getMultiplier();
    }

    public int getScore()              { return score; }
    public void reset()                { this.score = 0; }

    public int maxPossible(int easy, int medium, int hard) {
        return (easy * 10 * DifficultyLevel.EASY.getMultiplier())
             + (medium * 10 * DifficultyLevel.MEDIUM.getMultiplier())
             + (hard * 10 * DifficultyLevel.HARD.getMultiplier());
    }

    public double percentage(int maxPossible) {
        if (maxPossible == 0) return 0;
        return (score * 100.0) / maxPossible;
    }
}
