package LMS;

public class AtmTest {

    static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String msg) {
            super(msg);
        }
    }

    static void withdraw(int balance, int amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        int left = balance - amount;

        System.out.println("Cash has been withdrawn successfully");
        System.out.println("Current balance in your account: " + left);
    }

    public static void main(String[] args) {

        int balance = 50000;

        try {
            withdraw(balance, 40000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
