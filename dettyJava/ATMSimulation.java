import java.util.Scanner;
public class ATMSimulation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int balance = 1000;
        while (true) {
            System.out.println("1. Deposit 2. Withdraw 3. Check Balance 4. Exist");
            System.out.println("Choose: ");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Deposit amount: ");
                    int deposit = input.nextInt();
                    balance = balance + deposit;
                    System.out.println("New balance: " + balance);
                    break;
                case 2:
                    System.out.print("Withdraw amount: ");
                    int withdraw = input.nextInt();
                    if (withdraw > balance) {
                        System.out.println("Not enough balance");
                    } else {
                        balance = balance - withdraw;
                        System.out.println("New balance: " + balance);
                    }
                    break;
                case 3:
                    System.out.println("Balance: " + balance);
                    break;
                case 4:
                    System.out.println("Bye");
                    break;
            }

            if (choice == 4) {
                break;
            }
        }
    }
}