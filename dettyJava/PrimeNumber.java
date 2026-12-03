import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        boolean isPrime = true;
        if (num < 2) {
            isPrime = false;
        } else {
            for (int number = 2; number < num; number++) {
                if (num % number == 0) {
                    isPrime = false;
                        break;
                }
            }
        }
        if (isPrime) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
        System.out.println("Prime numbers from 1 to " + num + ":");
        for (int digit = 2; digit <= num; digit++) {
            boolean prime = true;
            for (int number = 2; number < digit; number++) {
                if (digit % number == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) {
                System.out.println(digit);
            }
        }
    }
}