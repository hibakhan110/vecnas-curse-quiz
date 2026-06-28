package strangerquiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizGame {

    private final ConsoleUI ui = new ConsoleUI();
    private final ScoreManager scoreManager = new ScoreManager();
    private final ResultManager resultManager = new ResultManager();
    private final List<Question> bank = new ArrayList<>();
    private Player player;

    public QuizGame() {
        loadQuestions();
    }

    public void start() {
        ui.showBanner();
        player = new Player(ui.askName());
        ui.showLine("\n  " + ConsoleUI.DIM + "Welcome, " + player.getName() + ". The portal is open." + ConsoleUI.RESET);

        boolean playing = true;
        while (playing) {
            DifficultyLevel chosen = ui.askDifficulty();
            List<Question> selected = pickQuestions(chosen);

            scoreManager.reset();
            player.reset();
            playRound(selected);
            showResult(selected);

            if (ui.askReviewAnswers()) reviewAnswers(selected);
            playing = ui.askPlayAgain();
        }
        ui.showLine("\n" + ConsoleUI.RED + "  Until the lights flicker again..." + ConsoleUI.RESET + "\n");
    }

    private List<Question> pickQuestions(DifficultyLevel level) {
        List<Question> chosen = new ArrayList<>();
        if (level == null) {
            chosen.addAll(bank);
        } else {
            for (Question q : bank)
                if (q.getDifficulty() == level) chosen.add(q);
        }
        Collections.shuffle(chosen);
        return chosen;
    }

    private void playRound(List<Question> questions) {
        ui.newLine();
        int total = questions.size();
        for (int i = 0; i < total; i++) {
            Question q = questions.get(i);
            ui.showProgress(i + 1, total);
            q.display();                             
            String answer = ui.askAnswer();
            if (q.checkAnswer(answer)) {
                player.addCorrect();
                scoreManager.addPoints(q.getDifficulty());
                ui.showFeedback(true, null);
            } else {
                player.addWrong();
                ui.showFeedback(false, q.getCorrectAnswerText());
            }
        }
    }

    private void showResult(List<Question> played) {
        int easy = 0, med = 0, hard = 0;
        for (Question q : played) {
            switch (q.getDifficulty()) {
                case EASY:   easy++;  break;
                case MEDIUM: med++;   break;
                case HARD:   hard++;  break;
            }
        }
        int max = scoreManager.maxPossible(easy, med, hard);
        double pct = scoreManager.percentage(max);
        ui.showLine(resultManager.buildResultBanner(player, scoreManager.getScore(), max, pct));
    }

    private void reviewAnswers(List<Question> played) {
        ui.showLine("\n" + ConsoleUI.RED + "  -- ANSWER LOG --" + ConsoleUI.RESET);
        int n = 1;
        for (Question q : played) {
            ui.showLine("  " + n + ". " + q.getPrompt());
            ui.showLine("     " + ConsoleUI.RED + "Answer: " + ConsoleUI.RESET + q.getCorrectAnswerText());
            n++;
        }
    }

    private void loadQuestions() {
        // ---------- EASY (10) ----------
        bank.add(new MultipleChoiceQuestion("Do you believe?", Arrays.asList("I believe", "I don’t believe", "I might believe", "I don’t care"), 0, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("What number marks Eleven?", Arrays.asList("001", "010", "011", "111"), 2, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("I am the dark reflection of your world.", Arrays.asList("Hawkins Lab", "Russia Base", "Upside Down", "Starcourt Mall"), 2, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("What game inspires their strategies?", Arrays.asList("Chess", "Dungeons & Dragons", "Monopoly", "Clue"), 1, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("Which town is cursed?", Arrays.asList("Salem", "Hawkins", "Hill Valley", "Riverdale"), 1, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("I control many, but I am one.", Arrays.asList("Demogorgon", "Vecna", "Mind Flayer", "Billy"), 2, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("What lab opened the gate?", Arrays.asList("MIT Lab", "Hawkins Lab", "NASA Lab", "Russian Lab"), 1, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("What does Dustin call his group of friends?", Arrays.asList("The party", "D&D crew", "The fellowship", "The demodogs"), 0, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("What’s Eleven’s favourite things to munch on?", Arrays.asList("Eggos", "Pringles", "Lays", "Oreos"), 0, DifficultyLevel.EASY));
        bank.add(new MultipleChoiceQuestion("In which fictional town does most of the story take place?", Arrays.asList("Hawkins", "Derry", "Riverdale", "Castle Rock"), 0, DifficultyLevel.EASY));

        // ---------- MEDIUM (10) ----------
        bank.add(new MultipleChoiceQuestion("What’s the real name of Eleven?", Arrays.asList("Rosie", "Jane", "Emma", "Sarah"), 1, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("If all creatures fall when one dies, what system is this?", Arrays.asList("Chain reaction", "Hive mind", "Loop system", "Echo system"), 1, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("What is Eleven’s power scientifically closest to?", Arrays.asList("Teleportation", "Telekinesis", "Invisibility", "Time control"), 1, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("What’s the real name of Vecna?", Arrays.asList("Victor Creel", "Henry Cavil", "Henry Creel", "Peter Ballard"), 2, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("Which song saves Max from Vecna?", Arrays.asList("Should i stay or should i go", "Material girl", "Running up that hill", "Every breath you take"), 2, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("What specific message does Will send via Morse Code?", Arrays.asList("RUN AWAY", "HE IS HERE", "CLOSE GATE", "KILL ME"), 2, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("What is the actual location of the Nina project silo?", Arrays.asList("Missile silo in Nevada", "Abandoned mine in Utah", "Fallout shelter in Arizona", "Bunker in New Mexico"), 0, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("When Eleven is in the 'Void', what is usually on the floor?", Arrays.asList("Grass", "Shallow Water", "Sand", "Red Lava"), 1, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("What do the boys call their science teacher?", Arrays.asList("Mr. Wheeler", "Mr. Clarke", "Mr. Brenner", "Mr. Hopper"), 1, DifficultyLevel.MEDIUM));
        bank.add(new MultipleChoiceQuestion("Who said: 'Code red? I got a code for you instead...'?", Arrays.asList("Eleven", "Mike", "Erica", "Dustin"), 2, DifficultyLevel.MEDIUM));

        // ---------- HARD (10) ----------
        bank.add(new MultipleChoiceQuestion("Reverse me, decode me, fear me: 414E434556 (Hex Reverse)", Arrays.asList("VECNA", "ANCVE", "ELEVEN", "CREEL"), 0, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("Why does Vecna show visions before attacking?", Arrays.asList("Testing victims", "Opening portals", "Breaking mental stability", "Time delay"), 2, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("The gate behaves like a shortcut in spacetime. What concept is this?", Arrays.asList("Black hole", "Wormhole", "Time loop", "Echo field"), 1, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("Kali = 008 = ???? (Binary Conversion)", Arrays.asList("1000", "1011", "1100", "1110"), 0, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("The only way out… requires the car that lasts.", Arrays.asList("1983 BMW 733i", "Porsche 911", "Ford Mustang GTD", "Lamborghini Miura"), 0, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("When Eleven touches the wall, it stretches. This suggests:", Arrays.asList("Solid matter", "Elastic membrane between dimensions", "Gas expansion", "Liquid pressure"), 1, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("Why do clocks behave strangely near the gate?", Arrays.asList("Gravity loss", "Sound interference", "Time dilation", "Memory glitch"), 2, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("What triggers Vecna’s curse?", Arrays.asList("Anger", "Fear & trauma", "Light", "Noise"), 1, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("Who is Will’s crush?", Arrays.asList("Mike", "Eleven", "Dustin", "Max"), 0, DifficultyLevel.HARD));
        bank.add(new MultipleChoiceQuestion("Suzie to Dustin: Tell me the constant that governs the quantum world.", Arrays.asList("6.6260725", "6.6266900", "6.62607004", "6.62607034"), 2, DifficultyLevel.HARD));
    }
}
