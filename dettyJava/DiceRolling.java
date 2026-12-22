import java.util.Random;
public class DiceRolling {
	public static void main(String[] args) {
		Random dice = new Random();
		int[] counts = new int[13];
		for (int number = 1; number <= 36000000; number++) {
			int dice1 = random.nextInt(6) + 1;
			int dice2 = random.nextInt(6) + 1;
			int sum = dice1 + dice2;
			counts[sum]++;
		}
		System.out.println("Sum\tFrequency");
		for (int number = 2; number <= 12; number++) {
			System.out.println(number + "\t" + counts[number]);
		}
	}
}
