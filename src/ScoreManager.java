public class ScoreManager {

    private int score;
    private int totalQuestions;
    private int correctAnswers;
    private int currentStreak;
    private int bestStreak;

    public ScoreManager() {
        reset();
    }

    public void recordAnswer(boolean isCorrect, String difficulty) {
        totalQuestions++;
        if (isCorrect) {
            correctAnswers++;
            currentStreak++;
            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }
            int points = basePointsFor(difficulty);
            if (currentStreak >= 3) {
                points += 5;
            }
            score += points;
        } else {
            currentStreak = 0;
        }
    }

    private int basePointsFor(String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "easy":   return 10;
            case "medium": return 20;
            case "hard":   return 30;
            default:       return 10;
        }
    }

    public int getLastTurnPoints(boolean wasCorrect, String difficulty) {
        if (!wasCorrect) return 0;
        int points = basePointsFor(difficulty);
        if (currentStreak >= 3) points += 5;
        return points;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public int getPercentage() {
        if (totalQuestions == 0) return 0;
        return (correctAnswers * 100) / totalQuestions;
    }

    public String getRank() {
        int percentage = getPercentage();
        if (percentage == 100) return "SHADOW MASTER";
        if (percentage >= 80)  return "DARK KNIGHT";
        if (percentage >= 60)  return "SHADOW WALKER";
        if (percentage >= 40)  return "GHOST APPRENTICE";
        return "FALLEN SOUL";
    }

    public void reset() {
        score = 0;
        totalQuestions = 0;
        correctAnswers = 0;
        currentStreak = 0;
        bestStreak = 0;
    }
}