//pemajurmey

import java.util.ArrayList;
import java.util.Random;

public class StudentGradeFilter {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>();
        Random rand = new Random();

        // Simulate 100 exam scores between 0 and 100
        for (int i = 0; i < 100; i++) {
            scores.add(rand.nextInt(101));
        }

        int distinctionCount = 0, passCount = 0, failCount = 0;

        for (int score : scores) {
            if (score >= 90) {
                System.out.println("Score: " + score + " -> Distinction");
                distinctionCount++;
            } else if (score >= 40) {
                System.out.println("Score: " + score + " -> Pass");
                passCount++;
            } else {
                System.out.println("Score: " + score + " -> Fail");
                failCount++;
            }
        }

        System.out.println("\n--- Summary ---");
        System.out.println("Distinctions: " + distinctionCount);
        System.out.println("Passes: " + passCount);
        System.out.println("Fails: " + failCount);
    }
}
