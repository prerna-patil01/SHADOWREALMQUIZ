import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    private static final List<Question> allQuestions = new ArrayList<>();

    static {
        allQuestions.add(new Question(
            "What does CPU stand for?",
            new String[]{"Central Processing Unit", "Computer Personal Unit", "Central Program Utility", "Core Processing Unit"},
            0, "easy"
        ));

        allQuestions.add(new Question(
            "Which language runs natively inside a web browser?",
            new String[]{"Java", "C++", "JavaScript", "Python"},
            2, "easy"
        ));

        allQuestions.add(new Question(
            "What does HTML stand for?",
            new String[]{"HyperText Markup Language", "High Text Machine Language", "HyperText Machine Links", "Hyper Transfer Markup Language"},
            0, "easy"
        ));

        allQuestions.add(new Question(
            "Which of these is a primitive data type in Java?",
            new String[]{"String", "Integer", "int", "Character"},
            2, "easy"
        ));

        allQuestions.add(new Question(
            "What symbol starts a single-line comment in Java?",
            new String[]{"#", "//", "/*", "--"},
            1, "easy"
        ));

        allQuestions.add(new Question(
            "Which loop is guaranteed to execute its body at least once?",
            new String[]{"for loop", "while loop", "do-while loop", "foreach loop"},
            2, "easy"
        ));

        allQuestions.add(new Question(
            "What does OOP stand for?",
            new String[]{"Object-Oriented Programming", "Open Output Processing", "Ordered Object Protocol", "Output Optimization Program"},
            0, "easy"
        ));

        allQuestions.add(new Question(
            "What is the output of: System.out.println(10 % 3)?",
            new String[]{"3", "1", "0", "2"},
            1, "medium"
        ));

        allQuestions.add(new Question(
            "Which data structure operates on the LIFO principle?",
            new String[]{"Queue", "Stack", "Array", "LinkedList"},
            1, "medium"
        ));

        allQuestions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implements", "super", "extends", "inherits"},
            2, "medium"
        ));

        allQuestions.add(new Question(
            "What is the time complexity of binary search?",
            new String[]{"O(n)", "O(n^2)", "O(log n)", "O(1)"},
            2, "medium"
        ));

        allQuestions.add(new Question(
            "Which access modifier makes a member visible only within its own class?",
            new String[]{"public", "protected", "default", "private"},
            3, "medium"
        ));

        allQuestions.add(new Question(
            "In Java, which interface must a class implement to be sortable by Collections.sort()?",
            new String[]{"Serializable", "Comparable", "Iterable", "Runnable"},
            1, "medium"
        ));

        allQuestions.add(new Question(
            "What value does an uninitialized int field hold in Java?",
            new String[]{"-1", "null", "0", "undefined"},
            2, "medium"
        ));

        allQuestions.add(new Question(
            "What does a NullPointerException indicate in Java?",
            new String[]{"Wrong method parameters", "Using a null reference as an object", "Integer division by zero", "Stack memory overflow"},
            1, "hard"
        ));

        allQuestions.add(new Question(
            "Which design pattern ensures only one instance of a class exists throughout a program?",
            new String[]{"Factory", "Observer", "Singleton", "Decorator"},
            2, "hard"
        ));

        allQuestions.add(new Question(
            "Which collection class stores key-value pairs and forbids duplicate keys?",
            new String[]{"ArrayList", "HashSet", "HashMap", "LinkedList"},
            2, "hard"
        ));

        allQuestions.add(new Question(
            "What is method overloading in Java?",
            new String[]{"Same name, same parameters", "Different names, same return type", "Same name, different parameters", "Inheriting a parent method"},
            2, "hard"
        ));

        allQuestions.add(new Question(
            "Which keyword prevents a class from being subclassed in Java?",
            new String[]{"static", "abstract", "final", "sealed"},
            2, "hard"
        ));

        allQuestions.add(new Question(
            "What is the primary purpose of the 'volatile' keyword in Java?",
            new String[]{"Prevent method overriding", "Ensure thread visibility of variable changes", "Mark a variable as constant", "Allocate memory on the heap"},
            1, "hard"
        ));
    }

    public static List<Question> getQuestionsByDifficulty(String difficulty) {
        List<Question> filtered = new ArrayList<>();
        for (Question q : allQuestions) {
            if (q.getDifficulty().equalsIgnoreCase(difficulty)) {
                filtered.add(q);
            }
        }
        Collections.shuffle(filtered);
        return filtered;
    }
}