package strangerquiz;

import java.util.Scanner;

/**
 * Handles all input/output and styling. Keeps the rest of the
 * code free of System.out clutter.
 */
public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    // ANSI color helpers
    public static final String RED    = "[91m";
    public static final String DIM    = "[2m";
    public static final String BOLD   = "[1m";
    public static final String RESET  = "[0m";

    public void showBanner() {
    System.out.println();

    // MAIN ASCII TITLE
    System.out.println(RED +
        " ██╗   ██╗███████╗ ██████╗███╗   ██╗ █████╗     ██████╗██╗   ██╗██████╗ ███████╗███████╗\n" +
        " ██║   ██║██╔════╝██╔════╝████╗  ██║██╔══██╗   ██╔════╝██║   ██║██╔══██╗██╔════╝██╔════╝\n" +
        " ██║   ██║█████╗  ██║     ██╔██╗ ██║███████║   ██║     ██║   ██║██████╔╝███████╗█████╗  \n" +
        " ╚██╗ ██╔╝██╔══╝  ██║     ██║╚██╗██║██╔══██║   ██║     ██║   ██║██╔══██╗╚════██║██╔══╝  \n" +
        "  ╚████╔╝ ███████╗╚██████╗██║ ╚████║██║  ██║   ╚██████╗╚██████╔╝██║  ██║███████║███████╗\n" +
        "   ╚═══╝  ╚══════╝ ╚═════╝╚═╝  ╚═══╝╚═╝  ╚═╝    ╚═════╝ ╚═════╝ ╚═╝  ╚═╝╚══════╝╚══════╝"
        + RESET);

    System.out.println(DIM +
        "     STRANGER THINGS INSPIRED QUIZ QUEST ESCAPE ROOM SIMULATION FROM THE OTHER SIDE"
        + RESET);

    System.out.println();
}

    public String askName() {
        System.out.print(RED + "  > Enter your codename: " + RESET);
        return scanner.nextLine();
    }

    public DifficultyLevel askDifficulty() {
        System.out.println();
        System.out.println(RED + "  Choose your descent:" + RESET);
        System.out.println("    [1] " + BOLD + "Flashlight Mode" + RESET + DIM + "   - Easy" + RESET);
        System.out.println("    [2] " + BOLD + "Hawkins Lab" + RESET + DIM + "       - Medium" + RESET);
        System.out.println("    [3] " + BOLD + "The Upside Down" + RESET + DIM + "   - Hard" + RESET);
        System.out.println("    [4] " + BOLD + "All Realms" + RESET + DIM + "        - Mixed (all 30)" + RESET);
        while (true) {
            System.out.print(RED + "  > Selection: " + RESET);
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1": return DifficultyLevel.EASY;
                case "2": return DifficultyLevel.MEDIUM;
                case "3": return DifficultyLevel.HARD;
                case "4": return null; // null signals "mixed"
                default:  System.out.println(DIM + "    Invalid input. Try again." + RESET);
            }
        }
    }

    public String askAnswer() {
        System.out.print(RED + "  > Your answer (A/B/C/D): " + RESET);
        return scanner.nextLine();
    }

    public boolean askPlayAgain() {
        System.out.print("\n" + RED + "  > Re-enter the portal? (Y/N): " + RESET);
        String s = scanner.nextLine().trim();
        return !s.isEmpty() && Character.toUpperCase(s.charAt(0)) == 'Y';
    }

    public boolean askReviewAnswers() {
        System.out.print(RED + "  > Review the correct transmissions? (Y/N): " + RESET);
        String s = scanner.nextLine().trim();
        return !s.isEmpty() && Character.toUpperCase(s.charAt(0)) == 'Y';
    }

    public void showProgress(int current, int total) {
        int filled = (int) (((double) current / total) * 20);
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < 20; i++) bar.append(i < filled ? "#" : "-");
        System.out.println(DIM + "  Signal: [" + RED + bar + DIM + "]   Question " +
                current + " / " + total + RESET);
    }

    public void showFeedback(boolean correct, String correctAnswer) {
        if (correct) {
            System.out.println("  " + RED + "[+] TRANSMISSION VERIFIED" + RESET);
        } else {
            System.out.println("  " + DIM + "[X] Signal lost. Correct answer: " + RESET + correctAnswer);
        }
        System.out.println();
    }

    public void showLine(String s)  { System.out.println(s); }
    public void newLine()           { System.out.println(); }
}
