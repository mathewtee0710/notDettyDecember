import java.util.Scanner;
public class Convert {
    static String toUpperCase(String text) {
        String result = "";
        for (int number = 0; number < text.length(); number++) {
            char letter = text.charAt(number);
            if (letter >= 'a' && letter <= 'z') {
                result = result + (char)(letter - ('a' - 'A'));
            } else {
                result = result + letter;
            }
        }
        return result;
    } 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a text: ");
        String text = input.nextLine();
        System.out.println(toUpperCase(text));
    }
}