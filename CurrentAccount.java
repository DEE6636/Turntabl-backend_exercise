public class CurrentAccount extends BankAccount {
    // Constructor without initial balance
    public CurrentAccount(String accountNumber, String accountHolderName) {
        super(accountNumber,accountHolderName,0.0);
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    // Constructor with initial balance
    public CurrentAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber,accountHolderName,balance);
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    @Override
    public double calculateInterest() {
        return balance * 0.02;
    }

    @Override
    public String toString() {
        return "CurrentAccount [Account Number=" + accountNumber +
                ", Account Holder=" + accountHolderName +
                ", Balance=" + balance + "]";
    }
}
