import java.util.Scanner;

class BankAccount {

    String accountHolder;
    int accountNumber;
    double balance;

    void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful!");
            System.out.println("Updated Balance: ₹" + balance);
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: ₹" + balance);
        }
    }
    void checkBalance() {
    System.out.println("Current Balance: ₹" + balance);
}

}  

public class BankManagementSystem {

    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    BankAccount account = new BankAccount();

    try {

        System.out.print("Enter Account Holder Name: ");
        account.accountHolder = sc.nextLine();

        System.out.print("Enter Account Number: ");
        account.accountNumber = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        account.balance = sc.nextDouble();

        System.out.println("\nAccount Created Successfully!");

        System.out.println("Account Holder: " + account.accountHolder);
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Balance: ₹" + account.balance);
        int choice;

do {

    System.out.println("\n===== MENU =====");
    System.out.println("1. Deposit");
    System.out.println("2. Withdraw");
    System.out.println("3. Check Balance");
    System.out.println("4. Exit");

    System.out.print("Enter your choice: ");
    choice = sc.nextInt();

switch (choice) {

    case 1:

    System.out.print("Enter amount to deposit: ");
    double depositAmount = sc.nextDouble();

    account.deposit(depositAmount);

    break;
    case 2:

    System.out.print("Enter amount to withdraw: ");
    double withdrawAmount = sc.nextDouble();

    account.withdraw(withdrawAmount);

    break;

    case 3:
    account.checkBalance();
    break;

    case 4:
        System.out.println("Thank you for using our Bank System!");
        break;

    default:
        System.out.println("Invalid Choice!");
}

} while (choice != 4);

}
catch(Exception e){
    System.out.println("Invalid Input! Please enter the correct data.");
}

sc.close();

}
}