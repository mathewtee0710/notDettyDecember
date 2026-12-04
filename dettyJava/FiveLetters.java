public class FiveLetters {
    static int countLongWords(String sentence) {
        int count = 0;
        int wordLength = 0;
        for (int number = 0; number < sentence.length(); number++) {
            if (sentence.charAt(number) == ' ') {
                if (wordLength > 5) {
                    count++;
                }
                wordLength = 0;
            } else {
                wordLength++;
            }
        }
        if (wordLength > 5) {
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countLongWords("It's not getting funny any longer again"));
    }
}