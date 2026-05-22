class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    private int balance = 5000;

    // synchronized method
    synchronized void withdraw(int amount) throws InsufficientBalanceException {
        if(amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }

        balance -= amount;
        System.out.println(Thread.currentThread().getName() +
                " withdrew Rs." + amount);

        System.out.println("Remaining Balance: Rs." + balance);
    }

    synchronized void deposit(int amount) {
        balance += amount;

        System.out.println(Thread.currentThread().getName() +
                " deposited Rs." + amount);

        System.out.println("Current Balance: Rs." + balance);
    }
}

class UserThread extends Thread {
    BankAccount account;

    UserThread(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    public void run() {
        try {
            account.deposit(1000);
            account.withdraw(3000);
            account.withdraw(5000);
        }
        catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

public class OnlineBankingSystem {
    public static void main(String[] args) {

        BankAccount obj = new BankAccount();

        UserThread t1 = new UserThread(obj, "User1");
        UserThread t2 = new UserThread(obj, "User2");

        t1.start();
        t2.start();
    }
}