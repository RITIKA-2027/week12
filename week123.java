class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) {
        super(msg);
    }
}
public class week123 {
    double balance = 2000;
    void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance)
            throw new InsufficientFundsException("Low balance!");
        balance -= amt;
        System.out.println("Balance left: " + balance);
    }
    public static void main(String[] args) {
        week123 b = new week123();
        try {
            b.withdraw(3000);  
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            b.withdraw(1000);   
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
