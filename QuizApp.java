import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer; // index (0-based)

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public boolean checkAnswer(int userAnswer) {
        return userAnswer == correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Questions List
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which language is used for Android development?",
                new String[]{"1. Python", "2. Java", "3. C++", "4. Swift"}, 1));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"1. implement", "2. extends", "3. inherits", "4. super"}, 1));
        questions.add(new Question("Which company developed Java?",
                new String[]{"1. Microsoft", "2. Apple", "3. Sun Microsystems", "4. Google"}, 2));

        int score = 0;

        System.out.println("===== Welcome to the Quiz! =====\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.question);

            for (String opt : q.options) {
                System.out.println(opt);
            }

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt() - 1;

            if (q.checkAnswer(answer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer was: " + (q.correctAnswer + 1) + "\n");
            }
        }

        System.out.println("===== Quiz Over! =====");
        System.out.println("Your Score: " + score + "/" + questions.size());

        sc.close();
    }
}
