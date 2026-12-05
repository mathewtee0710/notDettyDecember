public class IndexArray {
    static int findIndex(int[] array, int value) {
        for (int number = 0; number < array.length; number++) {
            if (array[number] == value) {
                return number;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40};
        System.out.println(findIndex(array, 30));
        System.out.println(findIndex(array, 99));
    }
}