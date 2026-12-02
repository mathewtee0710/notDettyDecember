public class CalculatePay {
    static int calculatePay(int successful) {
        int rate;
        if (successful < 50) {
            rate = 160;
        } else if (successful < 60) {
            rate = 200;
        } else if (successful < 70) {
            rate = 250;
        } else {
            rate = 500;
        }
        return successful * rate + 5000;
    }
    public static void main(String[] args) {
        System.out.println(calculatePay(80));
        System.out.println(calculatePay(25));
    }
}