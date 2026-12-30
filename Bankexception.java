
class InsufficientBalanceException extends java.lang.Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Bankexception {

    public static void main(String[] args) {

        int balance = 2000;
        int withdraw = 5000;

        try {

            if (withdraw > balance) {
                throw new InsufficientBalanceException("Insufficient balance");
            }

            balance = balance - withdraw;

            System.out.println("Remaining balance: " + balance);
        }

        catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        }
    }
}
