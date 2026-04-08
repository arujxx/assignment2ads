import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static AccountList accounts = new AccountList();
    static Stack<String> history = new Stack<>();
    static Queue<String> billQueue = new LinkedList<>();
    static Queue<BankAccount> requestQueue = new LinkedList<>();

    static BankAccount[] arrayAccounts = new BankAccount[3];

    static void fillArray() {
        arrayAccounts[0] = new BankAccount("A101", "Aru", 150000);
        arrayAccounts[1] = new BankAccount("A102", "Dilya", 220000);
        arrayAccounts[2] = new BankAccount("A103", "Dasha", 180000);
    }

    static void showArrayAccounts() {
        System.out.println("Array accounts:");
        for (int i = 0; i < arrayAccounts.length; i++) {
            System.out.println((i + 1) + ". " + arrayAccounts[i].username +
                    " | " + arrayAccounts[i].accountNumber +
                    " | Balance: " + arrayAccounts[i].balance);
        }
    }

    static void addAccount() {
        System.out.print("Enter account number: ");
        String number = sc.next();

        System.out.print("Enter username: ");
        String username = sc.next();

        System.out.print("Enter balance: ");
        double balance = sc.nextDouble();

        accounts.add(new BankAccount(number, username, balance));
        System.out.println("Account added successfully");
    }

    static void searchAccount() {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount account = accounts.find(username);

        if (account == null) {
            System.out.println("Account not found");
        } else {
            System.out.println("Found: " + account.username +
                    " | " + account.accountNumber +
                    " | Balance: " + account.balance);
        }
    }

    static void deposit() {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount account = accounts.find(username);

        if (account == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        account.balance += amount;
        history.push("Deposit " + amount + " to " + account.username);

        System.out.println("New balance: " + account.balance);
    }

    static void withdraw() {
        System.out.print("Enter username: ");
        String username = sc.next();

        BankAccount account = accounts.find(username);

        if (account == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (account.balance < amount) {
            System.out.println("Not enough money");
            return;
        }

        account.balance -= amount;
        history.push("Withdraw " + amount + " from " + account.username);

        System.out.println("New balance: " + account.balance);
    }

    static void addBill() {
        sc.nextLine();
        System.out.print("Enter bill name: ");
        String bill = sc.nextLine();

        billQueue.add(bill);
        history.push("Bill payment: " + bill);

        System.out.println("Added: " + bill);
    }

    static void processBill() {
        if (billQueue.isEmpty()) {
            System.out.println("No bills in queue");
            return;
        }

        System.out.println("Processing: " + billQueue.poll());
    }

    static void showBills() {
        if (billQueue.isEmpty()) {
            System.out.println("Bill queue is empty");
            return;
        }

        System.out.println("Bill queue:");
        for (String bill : billQueue) {
            System.out.println(bill);
        }
    }

    static void addRequest() {
        System.out.print("Enter account number: ");
        String number = sc.next();

        System.out.print("Enter username: ");
        String username = sc.next();

        System.out.print("Enter balance: ");
        double balance = sc.nextDouble();

        requestQueue.add(new BankAccount(number, username, balance));
        System.out.println("Request added");
    }

    static void processRequest() {
        if (requestQueue.isEmpty()) {
            System.out.println("No requests");
            return;
        }

        BankAccount account = requestQueue.poll();
        accounts.add(account);
        System.out.println("Request processed for: " + account.username);
    }

    static void showRequests() {
        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests");
            return;
        }

        System.out.println("Pending requests:");
        for (BankAccount account : requestQueue) {
            System.out.println(account.username + " | " + account.accountNumber + " | " + account.balance);
        }
    }

    static void showLastTransaction() {
        if (history.isEmpty()) {
            System.out.println("No transactions");
            return;
        }

        System.out.println("Last transaction: " + history.peek());
    }

    static void undoTransaction() {
        if (history.isEmpty()) {
            System.out.println("No transactions to undo");
            return;
        }

        System.out.println("Undo -> " + history.pop());
    }

    static void bankMenu() {
        while (true) {
            System.out.println("\nBank Menu");
            System.out.println("1. Submit account opening request");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Add bill payment");
            System.out.println("5. Back");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                addRequest();
            } else if (choice == 2) {
                deposit();
            } else if (choice == 3) {
                withdraw();
            } else if (choice == 4) {
                addBill();
            } else if (choice == 5) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    static void atmMenu() {
        while (true) {
            System.out.println("\nATM Menu");
            System.out.println("1. Balance enquiry");
            System.out.println("2. Withdraw");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                searchAccount();
            } else if (choice == 2) {
                withdraw();
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Area");
            System.out.println("1. View pending account requests");
            System.out.println("2. Process next account request");
            System.out.println("3. View bill payment queue");
            System.out.println("4. Process next bill payment");
            System.out.println("5. Show all bank accounts");
            System.out.println("6. Show last transaction");
            System.out.println("7. Undo last transaction");
            System.out.println("8. Show array accounts");
            System.out.println("9. Back");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                showRequests();
            } else if (choice == 2) {
                processRequest();
            } else if (choice == 3) {
                showBills();
            } else if (choice == 4) {
                processBill();
            } else if (choice == 5) {
                accounts.showAll();
            } else if (choice == 6) {
                showLastTransaction();
            } else if (choice == 7) {
                undoTransaction();
            } else if (choice == 8) {
                showArrayAccounts();
            } else if (choice == 9) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    public static void main(String[] args) {
        fillArray();

        accounts.add(new BankAccount("B201", "Arman", 100000));
        accounts.add(new BankAccount("B202", "Aruzhan", 120000));

        while (true) {
            System.out.println("\nMini Banking Menu");
            System.out.println("1. Enter Bank");
            System.out.println("2. Enter ATM");
            System.out.println("3. Admin Area");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                bankMenu();
            } else if (choice == 2) {
                atmMenu();
            } else if (choice == 3) {
                adminMenu();
            } else if (choice == 4) {
                System.out.println("Program finished");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}