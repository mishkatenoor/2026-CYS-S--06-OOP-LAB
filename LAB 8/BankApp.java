
    public class BankApp {

        public static void main(String[] args) {

            Bank bank = new Bank("National Bank");

            // Creating persons
            Person p1 = new Person(
                    "Ali Ahmed",
                    "35202-1234567-1",
                    "03001234567"
            );

            Person p2 = new Person(
                    "Ahmed Khan",
                    "35202-7654321-2",
                    "03111234567"
            );

            // Adding clients
            Client c1 = bank.addClient(p1);
            Client c2 = bank.addClient(p2);

            // Adding accounts
            Account a1 = bank.addAccount("A101", 5000, c1);
            Account a2 = bank.addAccount("A102", 3000, c1);
            Account a3 = bank.addAccount("A103", 7000, c2);

            // Display bank details
            System.out.println("===== BANK DETAILS =====");
            System.out.println(bank);

            // Deposit
            System.out.println("\n===== DEPOSIT =====");
            c1.deposit(2000, "A101");
            System.out.println("New Balance: " + a1.getAmount());

            // Withdraw
            System.out.println("\n===== WITHDRAW =====");
            c1.withdraw(1000, "A101");
            System.out.println("Remaining Balance: " + a1.getAmount());

            // Client total amount
            System.out.println("\n===== CLIENT TOTAL =====");
            System.out.println(c1.totalAmount());

            // Search account
            System.out.println("\n===== SEARCH ACCOUNT =====");
            Account found = bank.searchAccount("A102");

            if (found != null) {
                System.out.println(found);
            } else {
                System.out.println("Account not found!");
            }

            // Search client using CNIC
            System.out.println("\n===== SEARCH CLIENT =====");
            Client foundClient =
                    bank.searchCustomerDetail("35202-1234567-1");

            if (foundClient != null) {
                System.out.println(foundClient);
            } else {
                System.out.println("Client not found!");
            }

            // Bank total
            System.out.println("\n===== BANK TOTAL =====");
            System.out.println(bank.totalAmount());

            // Remove client
            System.out.println("\n===== REMOVE CLIENT =====");

            boolean removed = bank.removeClient(c2.getId());

            System.out.println("Client Removed: " + removed);

            System.out.println(bank);
        }
    }


