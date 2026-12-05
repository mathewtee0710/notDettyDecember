public class EvenIndexes{
    static void printEvenIndexes(String word) {
        for (int number = 0; number < word.length(); number++) {
            if (number % 2 == 0) {
                System.out.println(word.charAt(number));
            }
        }
    }

    public static void main(String[] args) {
        printEvenIndexes("breakfast");
    }
}