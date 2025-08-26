import java.util.Scanner;


class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public void openAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        accountHolderName = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();
    }

    public void displayAccount() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }


    public boolean search(int acn) {
        if (accountNumber == acn) {
            displayAccount();
            return true;
        }
        return false;
    }
}
class bankdemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many accounts you want to create? ");
        int n = sc.nextInt();
        BankAccount[] accounts = new BankAccount[n];


        for (int i = 0; i < n; i++) {
            accounts[i] = new BankAccount();
            System.out.println("\nEnter details for Account " + (i + 1));
            accounts[i].openAccount(sc);
        }

        int choice;
        do {
            System.out.println("\n=== Banking Menu ===");
            System.out.println("1. Display All Accounts");
            System.out.println("2. Search Account by Number");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (BankAccount acc : accounts) {
                        acc.displayAccount();
                    }
                    break;

                case 2:
                    System.out.print("Enter account number to search: ");
                    int acn = sc.nextInt();
                    boolean found = false;
                    for (BankAccount acc : accounts) {
                        if (acc.search(acn)) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice!=3);
 }
}
