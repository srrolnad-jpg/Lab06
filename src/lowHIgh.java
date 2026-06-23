import java.util.Random;
import java.util.random.RandomGenerator;
import java.util.Scanner;



public class lowHIgh {
    public static void main(String[] args) {

        Random rnd = new Random();
        Scanner in = new Scanner(System.in);

        int target = rnd.nextInt(10 + 1);
        int guess = 0;

        System.out.println("Guess your number");
        if (in.hasNextInt()) {

        do {
            guess = in.nextInt();
            if (guess == target) {
                System.out.println("You Guesed it!");
            } else if (guess > target) {
                System.out.println("High");
            } else {
                System.out.println("low");
            }
        } while (guess < 1 || guess > 10);
            System.out.println("Target was" + target);
        }
    }
}