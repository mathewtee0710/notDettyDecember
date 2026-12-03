import java.util.Scanner;
public class GuessGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = 7;
        while (true) {
            System.out.print("Guess the number: ");
            int guess = input.nextInt();
            if (guess == secret) {
                System.out.println("Correct");
                break;
            } else if (guess > secret) {
                System.out.println("Too high");
            } else {
                System.out.println("Too low");
            }
        }
    }
}