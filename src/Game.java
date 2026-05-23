import java.util.List;
import java.util.Scanner;

public class Game {

    private final Scanner scanner;
    private final ScoreManager scoreManager;
    private boolean running;

    public Game() {
        scanner = new Scanner(System.in);
        scoreManager = new ScoreManager();
        running = true;
    }

    public void start() {
        UI.showSplashScreen();
        while (running) {
            UI.showMainMenu();
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    navigateToDifficultyMenu();
                    break;
                case "2":
                    showHowToPlay();
                    break;
                case "3":
                    exitGame();
                    break;
                default:
                    UI.showInvalidInput();
                    break;
            }
        }
    }

    private void showHowToPlay() {
        UI.showHowToPlay();
        scanner.nextLine();
    }

    private void navigateToDifficultyMenu() {
        boolean choosingDifficulty = true;
        while (choosingDifficulty) {
            UI.showDifficultyMenu();
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    runQuiz("easy");
                    choosingDifficulty = false;
                    break;
                case "2":
                    runQuiz("medium");
                    choosingDifficulty = false;
                    break;
                case "3":
                    runQuiz("hard");
                    choosingDifficulty = false;
                    break;
                case "4":
                    choosingDifficulty = false;
                    break;
                default:
                    UI.showInvalidInput();
                    break;
            }
        }
    }

    private void runQuiz(String difficulty) {
        scoreManager.reset();
        List<Question> questions = QuestionBank.getQuestionsByDifficulty(difficulty);

        if (questions.isEmpty()) {
            System.out.println("  No questions available for this difficulty.");
            UI.sleep(1000);
            return;
        }

        int questionIndex = 0;
        while (questionIndex < questions.size()) {
            Question current = questions.get(questionIndex);
            UI.showQuestion(
                questionIndex + 1,
                questions.size(),
                current,
                scoreManager.getScore(),
                scoreManager.getCurrentStreak()
            );

            String rawInput = scanner.nextLine().trim().toUpperCase();
            int selectedIndex = parseLetterToIndex(rawInput);

            if (selectedIndex == -1) {
                UI.showInvalidInput();
                continue;
            }

            boolean isCorrect = (selectedIndex == current.getCorrectIndex());
            int scoreBefore = scoreManager.getScore();
            scoreManager.recordAnswer(isCorrect, difficulty);
            int pointsEarned = scoreManager.getScore() - scoreBefore;

            if (isCorrect) {
                UI.showCorrectFeedback(pointsEarned, scoreManager.getCurrentStreak());
            } else {
                String[] letters = {"A", "B", "C", "D"};
                int correctIdx = current.getCorrectIndex();
                String label = letters[correctIdx] + " - " + current.getOptions()[correctIdx];
                UI.showWrongFeedback(label);
            }

            questionIndex++;
        }

        UI.showFinalResult(scoreManager, difficulty);
        handlePostGameMenu();
    }

    private int parseLetterToIndex(String letter) {
        switch (letter) {
            case "A": return 0;
            case "B": return 1;
            case "C": return 2;
            case "D": return 3;
            default:  return -1;
        }
    }

    private void handlePostGameMenu() {
        UI.showReplayMenu();
        String input = scanner.nextLine().trim();
        switch (input) {
            case "1":
                navigateToDifficultyMenu();
                break;
            case "2":
                break;
            case "3":
                exitGame();
                break;
            default:
                UI.showInvalidInput();
                break;
        }
    }

    private void exitGame() {
        UI.showExitScreen();
        running = false;
        scanner.close();
    }
}