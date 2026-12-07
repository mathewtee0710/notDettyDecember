public class SortingArray {
    public static int[] mergeSorted(int[] array1, int[] array2) {
        int[] result = new int[array1.length + array2.length];
        int num = 0;
        int number = 0;
        for (int digit = 0; digit < result.length; digit++) {
            if (number >= array2.length) {
                result[digit] = array1[num];
                num++; 
            } else if (num >= array1.length) {
                result[digit] = array2[number];
                number++;
            } else if (array1[num] < array2[number]) {
                result[digit] = array1[num];
                num++;
            } else {
                result[digit] = array2[number];
                number++;
            }
        }
        return result;
    }
    public static void printArray(int[] array) {
        System.out.print("[");
        for (int num = 0; num < array.length; num++) {
            System.out.print(array[num]);
            if (num < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    public static void main(String[] args) {
        int[] result = mergeSorted(new int[] {1, 2, 5}, new int[] {3, 4, 6});
        printArray(result);
    }
}