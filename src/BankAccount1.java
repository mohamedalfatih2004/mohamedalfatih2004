public class BankAccount1 {

    private final String accountHolder;
    private final String accountNumber;
    private double balance;

    
    public BankAccount1(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
    }

    
    public double getBalance() {
        return balance;
    }

    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        }
    }

   
    public void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

   
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: $" + balance);
    }

   
    public static void main(String[] args) {
        BankAccount1 account1 = new BankAccount1("Elisha Benson", "12345", 500.0);

        account1.printAccountDetails();

        account1.deposit(200.0);
        account1.printAccountDetails();

        account1.withdraw(100.0);
        account1.printAccountDetails();

        account1.withdraw(700.0);
        account1.printAccountDetails();

        for (int i = 1; i <= 3; i++) {
            account1.deposit(50.0 * i);
            account1.withdraw(20.0 * i);
            account1.printAccountDetails();
        }

        System.out.println("Final Balance: $" + account1.getBalance());
    }
}