public class AccountList {
    Node head;

    public void add(BankAccount account) {
        Node newNode = new Node(account);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public BankAccount find(String username) {
        Node current = head;

        while (current != null) {
            if (current.data.username.equalsIgnoreCase(username)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public void showAll() {
        if (head == null) {
            System.out.println("No accounts");
            return;
        }

        Node current = head;
        int i = 1;

        while (current != null) {
            System.out.println(i + ". " + current.data.username +
                    " | " + current.data.accountNumber +
                    " | Balance: " + current.data.balance);
            current = current.next;
            i++;
        }
    }
}