import java.util.Scanner;

public class Asterisks {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String result = "";
    while (true) {
        System.out.print("Enter number 1 to 15: (22 to stop) ");
        int number = input.nextInt();
        if (number == 22) {
            break;
        }
        if (number < 1 || number > 15) {
            System.out.println("Invalid number");
            continue;
        }
        String asterisks = "";
        for (int num = 0; num < number; num++) {
            asterisks = asterisks + "*";
        } 
        result = result + asterisks + "\n";
      }
      System.out.println(result);
    }
}