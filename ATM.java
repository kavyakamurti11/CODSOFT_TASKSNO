import java.util.Scanner;

// REQUIREMENT 1: Class that represents the ATM machine
public class ATM {

    private BankAccount account;                 // REQUIREMENT 5: ATM is connected to the account
    private Scanner sc = new Scanner(System.in);

    public ATM(BankAccount account) {
        this.account = account;
    }

    // REQUIREMENT 3: checkBalance()
    public void checkBalance() {
        System.out.println("Your balance is: Rs. " + account.getBalance());
    }

    // REQUIREMENT 3: deposit(amount)
    public void deposit(double amount) {
        if (amount <= 0) {                                        // REQUIREMENT 6: validation
            System.out.println("Deposit failed: enter an amount greater than 0.");
        } else {
            account.deposit(amount);                              // REQUIREMENT 5: modifies balance
            System.out.println("Deposit successful.");            // REQUIREMENT 7: message
            checkBalance();
        }
    }

    // REQUIREMENT 3: withdraw(amount)
    public void withdraw(double amount) {
        if (amount <= 0) {                                        // REQUIREMENT 6: validation
            System.out.println("Withdrawal failed: enter an amount greater than 0.");
        } else if (amount > account.getBalance()) {               // REQUIREMENT 6: sufficient balance
            System.out.println("Withdrawal failed: insufficient balance.");
        } else {
            account.withdraw(amount);                             // REQUIREMENT 5: modifies balance
            System.out.println("Withdrawal successful. Please take your cash."); // REQUIREMENT 7
            checkBalance();
        }
    }

    // Safe input: asks again if the user types letters
    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private double readAmount(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Please enter a valid amount.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    // REQUIREMENT 2: User interface (menu)
    public void start() {
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            choice = readInt("Choose an option: ");

            if (choice == 1) {
                checkBalance();
            } else if (choice == 2) {
                deposit(readAmount("Enter amount to deposit: "));
            } else if (choice == 3) {
                withdraw(readAmount("Enter amount to withdraw: "));
            } else if (choice == 4) {
                System.out.println("Thank you for using the ATM!");
            } else {
                System.out.println("Wrong choice. Please choose 1 to 4.");   // REQUIREMENT 7
            }
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000);   // starting balance
        ATM atm = new ATM(account);
        atm.start();
    }
}

// REQUIREMENT 4: Class that represents the user's bank account (stores the balance)
class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        balance = balance - amount;
    }
}