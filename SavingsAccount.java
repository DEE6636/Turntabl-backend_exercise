public class SavingsAccount extends BankAccount implements LoanAccount {
    public SavingsAccount(String accountNumber, String accountHolderName) {
        super(accountNumber, accountHolderName,0.0);
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0;
    }

    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName,balance);
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    @Override
    public double calculateInterest() {
        return balance * 0.04;
    }

    @Override
    public String toString() {
        return "SavingsAccount [Account Number=" + accountNumber +
                ", Account Holder=" + accountHolderName +
                ", Balance=" + balance + "]";
    }

    @Override
    public void applyForLoan() {
        System.out.println("Loan applied for Savings Account: " + accountNumber);
    }
}
