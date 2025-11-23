import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        int hightScore = loadHighScore();
        while (true) {
            int number = rand.nextInt(50) + 1;
            int attempts = 0;
            int maxAttempts = 5;
            int timeLimit = 10;
            System.out.println("-------------------------------------------------");
            System.out.println("🎲Guess the Number from 1 to 50.");
            System.out.println("⏳You have " + timeLimit + " seconds per attempt!");
            System.out.println("-------------------------------------------------");
            while (attempts < maxAttempts) {
                System.out.print("Attempt " + (attempts + 1) + " Enter your guess:");
                long start = System.currentTimeMillis();
                String input = sc.nextLine();
                long end = System.currentTimeMillis();
                long timeTaken = (end - start) / 1000;
                if (timeTaken > timeLimit) {
                    System.out.println("⏲ Time's up! You took " + timeTaken + " seconds");
                    System.out.println("❌Attempt wasted!!!");
                    attempts++;
                    continue;
                }
                try {
                    int guess = Integer.parseInt(input);
                    attempts++;
                    if (guess == number) {
                        System.out.println("🎉Correct! You guessed it!");
                        score += 10;
                        break;
                    } else if (guess < number) {
                        System.out.println("📉Too Low!!!");
                    } else {
                        System.out.println("📈Too High!!!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌Invalid Number");
                }
            }
            if (attempts == maxAttempts) {
                System.out.println("😢Out of attempts! the number was " + number + ".");
                score -= 5;
                System.out.println("🏆Current Score: " + score);
            }
            if (score > hightScore) {
                System.out.println("🎉 New High Score!");
                hightScore = score;
                saveHighScore(hightScore);
            }
            System.out.println("🥇 High Score:" + hightScore);
            System.out.print("🔁 Do you want to replay again? (Yes?No): ");
            String choice = sc.nextLine().trim().toLowerCase();
            if (!choice.equals("yes")) {
                System.out.println("🎯 Final Score: " + score);
                System.out.println("🥇 High Score: " + hightScore);
                System.out.println("👏 Thanks for playing!");
                break;

            }
        }
        sc.close();
    }

    private static int loadHighScore() {
        try (BufferedReader br = new BufferedReader(new FileReader("highscore.txt"))) {
            return Integer.parseInt(br.readLine());
        } catch (Exception e) {
            return 0;
        }
    }

    private static void saveHighScore(int score) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("highscore.txt"))) {
            bw.write(String.valueOf(score));
        } catch (Exception e) {
            System.out.println("⚠ Unable to save high score.");
        }
    }
}
