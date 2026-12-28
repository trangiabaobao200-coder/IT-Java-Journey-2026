import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        //...
    }

    public static boolean number_checker(int uInput, int rand) {
        // int count = 0;

        // while (count <= 0)
        //     if (uInput != rand) {}
            
        //     count++;
        // }
    }

    public static void rand_num() {
        Random rand = new Random();
        int min, max;
        min = 1;
        max = 100;

        int getANumber = rand.nextInt(max - min + 1);

        System.out.println("Random number: ");
        System.out.println(getANumber);
    }
    public static int input(){
        while (true) { 
            try {
                System.out.println("Type an integer: ");
                int userInput = Integer.parseInt(scanner.nextLine());
                return userInput;
            } catch (Exception e) {
                System.out.println("Please type an integer. Try again.");
            }
        }
    }
}