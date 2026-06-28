package strangerquiz;

/**
 * Abstract base class for any kind of question.
 * Demonstrates ABSTRACTION - subclasses decide how to present and validate.
 */
public abstract class Question {
    private final String prompt;
    private final DifficultyLevel difficulty;

    public Question(String prompt, DifficultyLevel difficulty) {
        this.prompt = prompt;
        this.difficulty = difficulty;
    }

    public String getPrompt()             { return prompt; }
    public DifficultyLevel getDifficulty(){ return difficulty; }

    // Abstract methods - must be implemented by subclasses (POLYMORPHISM)
    public abstract void display();
    public abstract boolean checkAnswer(String userInput);
    public abstract String getCorrectAnswerText();
}
