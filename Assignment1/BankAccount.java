package Assignment1;

public class BankAccount {
    // Attributes
        String accountNumber;
        double balance;

        // Constructor
        BankAccount(String accNo, double bal) {
            accountNumber = accNo;
            balance = bal;
        }

        // Method to deposit money
        void deposit(double amount) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }

        // Method to withdraw money
        void withdraw(double amount) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                System.out.println("Insufficient Balance!");
            }
        }

        // Method to display account details
        void display() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: " + balance);
        }

        public static void main(String[] args) {

            BankAccount acc1 = new BankAccount("1234567890", 5000);

            acc1.display();
            System.out.println();

            acc1.deposit(2000);
            acc1.withdraw(3000);

            System.out.println();
            acc1.display();
        }
    }

