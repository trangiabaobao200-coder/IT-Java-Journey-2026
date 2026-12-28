import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int randNumber = rand_num();

        //System.out.println(randNumber);
        guess_number(randNumber);
    }

    public static void guess_number(int rand) {
        int attempt = 7;

        while (attempt != 0) {
            int uInput = input();

            if (uInput > rand) {
                attempt--;
                System.out.printf("Your number is greater than the target. Try again. (attempt %d)\n", attempt);
            } else if (uInput < rand) {
                attempt--;
                System.out.printf("Your number is lower than the target. Try again. (attempt %d)\n", attempt);
            } else {
                System.out.println("That's correct! Very nice.");
            }
        }
        System.out.println("Out of attempts. Game over!");
    }

    public static int rand_num() {
        Random rand = new Random();
        int min, max;
        min = 1;
        max = 100;

        int getANumber = rand.nextInt(max - min + 1);
        return getANumber;
    }
    public static int input(){
        while (true) { 
            try {
                System.out.print("Guess a number [1 - 100]: ");
                int userInput = Integer.parseInt(scanner.nextLine());
                return userInput;
            } catch (Exception e) {
                System.out.println("Please type an integer. Try again.");
            }
        }
    }
}