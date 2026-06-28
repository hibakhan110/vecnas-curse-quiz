package strangerquiz;

/**
 * the final result message based on the player's percentage.
 */
public class ResultManager {

    public String getRank(double percentage) {
        if (percentage >= 90) return "* MIND-FLAYER SLAYER *";
        if (percentage >= 75) return "Hawkins Bureau Detective";
        if (percentage >= 60) return "Junior Demogorgon Hunter";
        if (percentage >= 40) return "Castle Byers Recruit";
        if (percentage >= 20) return "Lost in the Upside Down";
        return "Eaten by a Demobat";
    }

    public String buildResultBanner(Player player, int score, int max, double pct) {
        String red    = "[91m";
        String reset  = "[0m";
        String bold   = "[1m";

        StringBuilder sb = new StringBuilder();
        sb.append(red).append("============================================================\n").append(reset);
        sb.append(red).append("            T R A N S M I S S I O N   E N D                \n").append(reset);
        sb.append(red).append("============================================================\n").append(reset);
        sb.append("\n");
        sb.append("  Operative   : ").append(bold).append(player.getName()).append(reset).append("\n");
        sb.append("  Correct     : ").append(player.getCorrectAnswers()).append("\n");
        sb.append("  Wrong       : ").append(player.getWrongAnswers()).append("\n");
        sb.append("  Score       : ").append(red).append(score).append(" / ").append(max).append(reset).append("\n");
        sb.append("  Percentage  : ").append(String.format("%.1f%%", pct)).append("\n");
        sb.append("  Rank        : ").append(red).append(bold).append(getRank(pct)).append(reset).append("\n");
        return sb.toString();
    }
}
