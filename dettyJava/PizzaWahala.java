import java.util.Scanner;
public class PizzaWahala {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of people: ");
        int people = input.nextInt();
        input.nextLine();
        System.out.print("Pizza type (Sapa size / Small Money / Big Boys / Odogwu): ");
        String pizzaType = input.nextLine();
        int slices;
        int pricePerBox;
        if (pizzaType.equals("Sapa size")) {
            slices = 4;
            pricePerBox = 2500;
        } else if (pizzaType.equals("Small Money")) {
            slices = 6;
            pricePerBox = 2900;
        } else if (pizzaType.equals("Big Boys")) {
            slices = 8;
            pricePerBox = 4000;
        } else {
            slices = 12;
            pricePerBox = 5200;
        }
        int boxes = people / slices;
        if (people % slices != 0) {
            boxes = boxes + 1;
        }
        int leftover = boxes * slices - people;
        int price = boxes * pricePerBox;
        System.out.println("Number of boxes of pizza to buy = " + boxes + " boxes");
        System.out.println("Number of leftover slices after serving = " + leftover + " slices");
        System.out.println("Price = " + price);
        
    }
}