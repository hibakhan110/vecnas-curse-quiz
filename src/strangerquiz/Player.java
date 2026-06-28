package strangerquiz;

/**
 * Represents the player. Demonstrates ENCAPSULATION -
 * fields are private, accessed via getters/setters.
 */
public class Player {
    private String name;
    private int correctAnswers;
    private int wrongAnswers;

    public Player(String name) {
        this.name = (name == null || name.isBlank()) ? "Agent X" : name.trim();
        this.correctAnswers = 0;
        this.wrongAnswers = 0;
    }

    public String getName()           { return name; }
    public void setName(String name)  { this.name = name; }

    public int getCorrectAnswers()    { return correctAnswers; }
    public int getWrongAnswers()      { return wrongAnswers; }

    public void addCorrect() { this.correctAnswers++; }
    public void addWrong()   { this.wrongAnswers++; }

    public void reset() {
        this.correctAnswers = 0;
        this.wrongAnswers = 0;
    }
}
