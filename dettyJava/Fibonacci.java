public class Fibonacci {
    public static void main(String[] args) {
        int firstNumber = 0;
        int secondNumber = 1;
        while (firstNumber <= 100) {
            System.out.println(firstNumber);
            int nextNumber = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = nextNumber;
        }
    }
}