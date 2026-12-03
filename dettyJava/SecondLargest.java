public class SecondLargest {
    static int secondLargest(int[] numbers) {
        int largest = [0];
        int second = [0];
        for (int num = 1; num < numbers.length; num++) {
            if (numbers[num] > largest) {
                second = largest;
                largest = numbers[num];
            } else if (numbers[num] > second && numbers[num] != largest) {
                second = numbers[num];
            }
        }
        return second;
    }
    public static void main(String[] args) {
        int[] array = {10, 5, 20, 8, 15};
        System.out.println(secondLargest(array));
    }
}