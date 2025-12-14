public class main {
    public static void main(String[] args) {
        int balance = 10;
        int payment_amount = 1000;
        int bonus;
        if (payment_amount >= 1000) {
            bonus = payment_amount / 100;
        } else {
            bonus = 0;
        }
            System.out.println(balance + payment_amount + bonus);

    }
    }
