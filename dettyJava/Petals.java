public class Petals {
    static boolean inLove(int flower1, int flower2) {
        if (flower1 % 2 == 0 && flower2 % 2 == 1) {
            return true;
        }
        if (flower1 % 2 == 1 && flower2 % 2 == 0) {
            return true;
        }
        return false;
    }      
    public static void main(String[] args) {
        System.out.println(inLove(1, 4));
        System.out.println(inLove(2, 2));
    }  
}