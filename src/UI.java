public class UI {

    private static final int WIDTH = 62;

    public static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void printDoubleLine() {
        System.out.println("+" + "=".repeat(WIDTH - 2) + "+");
    }

    private static void printThinLine() {
        System.out.println("+" + "-".repeat(WIDTH - 2) + "+");
    }

    private static void printEmpty() {
        System.out.println("|" + " ".repeat(WIDTH - 2) + "|");
    }

    private static void printCentered(String text) {
        int innerWidth = WIDTH - 2;
        int totalPad = innerWidth - text.length();
        int leftPad = totalPad / 2;
        int rightPad = totalPad - leftPad;
        if (leftPad < 0) leftPad = 0;
        if (rightPad < 0) rightPad = 0;
        System.out.println("|" + " ".repeat(leftPad) + text + " ".repeat(rightPad) + "|");
    }

    private static void printLeft(String text) {
        int rightPad = WIDTH - 2 - 3 - text.length();
        if (rightPad < 0) rightPad = 0;
        System.out.println("|  " + text + " ".repeat(rightPad) + " |");
    }

    public static void showLoadingBar(String label, int steps) {
        System.out.print("  " + label + "  [");
        for (int i = 0; i < steps; i++) {
            System.out.print("#");
            sleep(25);
        }
        System.out.println("]  DONE");
        sleep(300);
    }

    public static void showSplashScreen() {
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("S H A D O W   R E A L M");
        printEmpty();
        printCentered("- Q U I Z -");
        printEmpty();
        printCentered("[ Where Knowledge Meets Darkness ]");
        printEmpty();
        printDoubleLine();
        System.out.println();
        showLoadingBar("AWAKENING THE SHADOW REALM", 36);
        sleep(400);
    }

    public static void showMainMenu() {
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("SHADOW REALM QUIZ");
        printEmpty();
        printDoubleLine();
        printEmpty();
        printCentered("M A I N   M E N U");
        printEmpty();
        printThinLine();
        printEmpty();
        printLeft("[1]  START QUEST");
        printEmpty();
        printLeft("[2]  HOW TO PLAY");
        printEmpty();
        printLeft("[3]  EXIT THE REALM");
        printEmpty();
        printDoubleLine();
        System.out.println();
        System.out.print("  ENTER YOUR CHOICE >> ");
    }

    public static void showHowToPlay() {
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("H O W   T O   P L A Y");
        printEmpty();
        printDoubleLine();
        printEmpty();
        printLeft("1. Select a difficulty: EASY, MEDIUM, or HARD");
        printEmpty();
        printLeft("2. Answer multiple-choice questions using A/B/C/D");
        printEmpty();
        printLeft("3. Points awarded per correct answer:");
        printLeft("      EASY    =>   10 pts per question");
        printLeft("      MEDIUM  =>   20 pts per question");
        printLeft("      HARD    =>   30 pts per question");
        printEmpty();
        printLeft("4. STREAK BONUS: +5 pts when you hit 3 in a row");
        printEmpty();
        printLeft("5. Your final RANK is based on accuracy (%):");
        printLeft("      100%          =>  SHADOW MASTER");
        printLeft("      80%  - 99%    =>  DARK KNIGHT");
        printLeft("      60%  - 79%    =>  SHADOW WALKER");
        printLeft("      40%  - 59%    =>  GHOST APPRENTICE");
        printLeft("      Below 40%     =>  FALLEN SOUL");
        printEmpty();
        printDoubleLine();
        System.out.println();
        System.out.print("  PRESS [ENTER] TO RETURN TO MENU >> ");
    }

    public static void showDifficultyMenu() {
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("S E L E C T   D I F F I C U L T Y");
        printEmpty();
        printDoubleLine();
        printEmpty();
        printLeft("[1]  EASY    --  The shadows are calm");
        printEmpty();
        printLeft("[2]  MEDIUM  --  The shadows are restless");
        printEmpty();
        printLeft("[3]  HARD    --  The shadows consume you");
        printEmpty();
        printThinLine();
        printEmpty();
        printLeft("[4]  BACK TO MAIN MENU");
        printEmpty();
        printDoubleLine();
        System.out.println();
        System.out.print("  ENTER YOUR CHOICE >> ");
    }

    public static void showQuestion(int number, int total, Question question, int score, int streak) {
        clearScreen();
        printDoubleLine();
        printCentered("SHADOW REALM QUIZ  //  QUESTION " + number + " OF " + total);
        printDoubleLine();
        printEmpty();
        printLeft("SCORE: " + score + "   |   STREAK: " + streak + (streak >= 3 ? "  [BONUS ACTIVE]" : ""));
        printEmpty();
        printThinLine();
        printEmpty();

        wrapAndPrintLeft(question.getText());

        printEmpty();
        printThinLine();
        printEmpty();

        String[] letters = {"A", "B", "C", "D"};
        String[] options = question.getOptions();
        for (int i = 0; i < options.length; i++) {
            printLeft("[" + letters[i] + "]  " + options[i]);
            printEmpty();
        }

        printDoubleLine();
        System.out.println();
        System.out.print("  YOUR ANSWER (A / B / C / D) >> ");
    }

    private static void wrapAndPrintLeft(String text) {
        int maxLen = WIDTH - 7;
        String[] words = text.split(" ");
        StringBuilder currentLine = new StringBuilder();
        for (String word : words) {
            if (currentLine.length() + word.length() + 1 > maxLen) {
                printLeft(currentLine.toString().trim());
                currentLine = new StringBuilder(word + " ");
            } else {
                currentLine.append(word).append(" ");
            }
        }
        if (currentLine.length() > 0) {
            printLeft(currentLine.toString().trim());
        }
    }

    public static void showCorrectFeedback(int pointsEarned, int streak) {
        System.out.println();
        printThinLine();
        printEmpty();
        printCentered(">> CORRECT! <<");
        printCentered("+" + pointsEarned + " POINTS EARNED");
        if (streak >= 3) {
            printCentered("STREAK BONUS INCLUDED  [" + streak + " IN A ROW]");
        }
        printEmpty();
        printThinLine();
        sleep(1300);
    }

    public static void showWrongFeedback(String correctAnswerLabel) {
        System.out.println();
        printThinLine();
        printEmpty();
        printCentered(">> INCORRECT <<");
        printCentered("CORRECT ANSWER: " + correctAnswerLabel);
        printEmpty();
        printThinLine();
        sleep(1500);
    }

    public static void showFinalResult(ScoreManager sm, String difficulty) {
        clearScreen();
        showLoadingBar("CALCULATING YOUR FATE", 36);
        sleep(400);
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("F I N A L   R E S U L T S");
        printEmpty();
        printDoubleLine();
        printEmpty();
        printCentered("DIFFICULTY  :  " + difficulty.toUpperCase());
        printEmpty();
        printThinLine();
        printEmpty();
        printCentered("TOTAL SCORE  :  " + sm.getScore() + " POINTS");
        printCentered("CORRECT      :  " + sm.getCorrectAnswers() + " / " + sm.getTotalQuestions());
        printCentered("ACCURACY     :  " + sm.getPercentage() + "%");
        printCentered("BEST STREAK  :  " + sm.getBestStreak());
        printEmpty();
        printThinLine();
        printEmpty();
        printCentered("YOUR RANK");
        printEmpty();
        printCentered(">>>  " + sm.getRank() + "  <<<");
        printEmpty();
        printDoubleLine();
        System.out.println();
    }

    public static void showReplayMenu() {
        printThinLine();
        printEmpty();
        printLeft("[1]  PLAY AGAIN");
        printLeft("[2]  RETURN TO MAIN MENU");
        printLeft("[3]  EXIT THE REALM");
        printEmpty();
        printDoubleLine();
        System.out.println();
        System.out.print("  ENTER YOUR CHOICE >> ");
    }

    public static void showExitScreen() {
        clearScreen();
        printDoubleLine();
        printEmpty();
        printCentered("THE SHADOW REALM AWAITS YOUR RETURN...");
        printEmpty();
        printCentered("FAREWELL, BRAVE SOUL.");
        printEmpty();
        printDoubleLine();
        sleep(1500);
        clearScreen();
    }

    public static void showInvalidInput() {
        System.out.println();
        System.out.println("  [!] INVALID INPUT. PLEASE TRY AGAIN.");
        sleep(900);
    }
}