package strangerquiz;

import java.util.List;

/**
 * Concrete multiple-choice question.
 * Demonstrates INHERITANCE (extends Question) and POLYMORPHISM
 * (overrides display, checkAnswer, getCorrectAnswerText).
 */
public class MultipleChoiceQuestion extends Question {

    private final List<String> options;     // exactly 4 options
    private final int correctIndex;         // 0..3

    public MultipleChoiceQuestion(String prompt,
                                  List<String> options,
                                  int correctIndex,
                                  DifficultyLevel difficulty) {
        super(prompt, difficulty);
        if (options == null || options.size() != 4)
            throw new IllegalArgumentException("Must provide exactly 4 options.");
        if (correctIndex < 0 || correctIndex > 3)
            throw new IllegalArgumentException("correctIndex must be 0-3.");
        this.options = options;
        this.correctIndex = correctIndex;
    }

    @Override
    public void display() {
        // Red-neon framed question card
        String red    = "[91m";
        String reset  = "[0m";
        String dim    = "[2m";

        System.out.println(red + "+----------------------------------------------------------+" + reset);
        System.out.println(red + "| " + reset + getPrompt());
        System.out.println(red + "+----------------------------------------------------------+" + reset);

        char letter = 'A';
        for (String option : options) {
            System.out.println("   " + red + "[" + letter + "]" + reset + "  " + option);
            letter++;
        }
        System.out.println(dim + "   (Difficulty: " + getDifficulty().getLabel() + ")" + reset);
    }

    @Override
    public boolean checkAnswer(String userInput) {
        if (userInput == null || userInput.isEmpty()) return false;
        char c = Character.toUpperCase(userInput.trim().charAt(0));
        int chosen = c - 'A';
        return chosen == correctIndex;
    }

    @Override
    public String getCorrectAnswerText() {
        char letter = (char) ('A' + correctIndex);
        return letter + ") " + options.get(correctIndex);
    }

    public List<String> getOptions() { return options; }
    public int getCorrectIndex()     { return correctIndex; }
}
