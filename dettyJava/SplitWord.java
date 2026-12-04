import java.util.Arrays;

public class SplitWord {

    static String[] ConvertWord(String text) {
        String[] words = new String[4];
        String word = "";
        int count = 0;

        for (int num = 0; num < text.length(); num++) {
            if (text.charAt(num) != ' ') {
                word += text.charAt(num);
            } else {
                words[count] = word;
                count++;
                word = "";
            }
        }

        if (text.length() > 0) {
            words[count] = word;
        }

        return words;
    }

    public static void main(String[] args) {
        String[] result = ConvertWord("i love programming: ");
        System.out.println(Arrays.toString(result));
    }
}