public class Sum {
    public static void main(String[] args) {
        int total = 0;
        for (int number = 1; number <= 100; number++) {
            if (number % 5 == 0) {
                total = total + number;
            }
        }
        System.out.println(total);
    }
}