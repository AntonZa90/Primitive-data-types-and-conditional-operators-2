public class main {
    public static void main(String[] args) {
        int balance = 10;
        int paymentAmount = 1000;
        int bonus;
        if (paymentAmount >= 1000) {
            bonus = paymentAmount / 100;
        } else {
            bonus = 0;
        }
        System.out.println(balance + paymentAmount + bonus);

    }
}
