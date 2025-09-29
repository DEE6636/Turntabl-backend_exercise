public class Main {
    public static void main(String[] args) {
        // Using abstraction: we don’t care HOW calculateInterest() works
        BankAccount sa = new SavingsAccount("SA123", "John Doe", 1000);
        BankAccount ca = new CurrentAccount("CA456", "Jane Smith", 2000);

        sa.displayAccountDetails();
        System.out.println("Interest: " + sa.calculateInterest());

        System.out.println();

        ca.displayAccountDetails();
        System.out.println("Interest: " + ca.calculateInterest());
    }
}
