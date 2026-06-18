//pemajurmey

import java.util.Random;

public class SurveyAnalyzer {
    public static void main(String[] args) {
        int[] responses = new int[50];
        Random rand = new Random();

        for (int i = 0; i < responses.length; i++) {
            responses[i] = rand.nextInt(5) + 1; // ratings 1 to 5
        }

        int[] freq = new int[6]; // index 0 unused
        for (int r : responses) {
            freq[r]++;
        }

        System.out.println("Survey Results:");
        for (int rating = 1; rating <= 5; rating++) {
            System.out.println("Rating " + rating + ": " + freq[rating] + " responses");
        }
    }
}
