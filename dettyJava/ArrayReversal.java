public class ArrayReversal{
    static void reverseArray(int[] array) {
        for (int number = 0; number < array.length / 2; number++) {
            int num = array.length - 1 - number;
            array[number] = array[number] + array[num];
            array[num] = array[number] - array[num];
            array[number] = array[number] - array[num];
        }
    }
    static void printArray(int[] array) {
        System.out.print("[");
        for (int number = 0; number < array.length; number++) {
            System.out.print(array[number]);
            if (number < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        reverseArray(array);
        printArray(array);
    }
}