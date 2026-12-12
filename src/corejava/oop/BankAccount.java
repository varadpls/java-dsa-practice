package corejava.oop;
public class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

   public BankAccount(String accountNumber, String holderName, double balance) {
       if (balance < 0) {
           throw new IllegalArgumentException("Initial balance cannot be negative");
       }
           this.accountNumber = accountNumber;
           this.holderName = holderName;
           this.balance = balance;
       }
   public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The amount deposited has to be positive");
        } else {
            balance += amount;
        }
    }

   public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The amount to be withdrawn has to be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Amount exceeds balance");
        } else {
            balance -= amount;
        }
    }
    public void transferTo(BankAccount recipient,double amount){
       if(recipient==null){
           throw new IllegalArgumentException("Recipient could not be found");
       }
        this.withdraw(amount);
        recipient.deposit(amount);
    }
   public double getBalance(){
        return this.balance;
    }
    @Override
   public String toString(){
        return String.format("Account Number: %s | Account holder: %s | Balance: $%.2f",accountNumber,holderName,balance);
    }
}
