
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class FileDriver {

    public static void loadData(Bank bank) {

        HashMap<String, Person> people = new HashMap<>();
        HashMap<String, Client> clients = new HashMap<>();

        // =================================
        // 1. READING PEOPLE FILE
        // =================================

        System.out.println("Loading People...");

        try (BufferedReader br =
                     new BufferedReader(new FileReader("people.csv"))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                // Skip empty lines
                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    System.out.println("Invalid people data: " + line);
                    continue;
                }

                String CNIC = data[0].trim();
                String name = data[1].trim();
                String phone = data[2].trim();

                if (CNIC.isEmpty() || name.isEmpty()
                        || phone.isEmpty()) {
                    System.out.println("Incomplete people data: " + line);
                    continue;
                }

                Person p = new Person(name, CNIC, phone);

                people.put(CNIC, p);
            }

            System.out.println("People loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error reading people.csv: "
                    + e.getMessage());
            return;
        }

        // =================================
        // 2. READING CLIENTS FILE
        // =================================

        System.out.println("\nLoading Clients...");

        try (BufferedReader br =
                     new BufferedReader(new FileReader("clients.csv"))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 2) {
                    System.out.println("Invalid client data: " + line);
                    continue;
                }

                String id = data[0].trim();
                String CNIC = data[1].trim();

                if (id.isEmpty() || CNIC.isEmpty()) {
                    System.out.println("Incomplete client data: " + line);
                    continue;
                }

                Person p = people.get(CNIC);

                if (p == null) {
                    System.out.println(
                            "Person not found for client: " + id);
                    continue;
                }

                if (clients.containsKey(id)) {
                    System.out.println("Duplicate client ID: " + id);
                    continue;
                }

                Client c = new Client(id, p);

                clients.put(id, c);
                bank.getClList().add(c);
            }

            System.out.println("Clients loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error reading clients.csv: "
                    + e.getMessage());
            return;
        }

        // =================================
        // 3. READING ACCOUNTS FILE
        // =================================

        System.out.println("\nLoading Accounts...");

        try (BufferedReader br =
                     new BufferedReader(new FileReader("accounts.csv"))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    System.out.println("Invalid account data: " + line);
                    continue;
                }

                String accountNo = data[0].trim();
                String amountText = data[1].trim();
                String clientId = data[2].trim();

                if (accountNo.isEmpty() || amountText.isEmpty()
                        || clientId.isEmpty()) {
                    System.out.println("Incomplete account data: " + line);
                    continue;
                }

                float amount;

                try {
                    amount = Float.parseFloat(amountText);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid account amount: " + line);
                    continue;
                }

                if (amount < 0) {
                    System.out.println("Negative amount not allowed: " + line);
                    continue;
                }

                Client c = clients.get(clientId);

                if (c == null) {
                    System.out.println(
                            "Client not found for account: " + accountNo);
                    continue;
                }

                Account a = new Account(accountNo, amount, c);

                bank.getAcList().add(a);
                c.addAccount(a);
            }

            System.out.println("Accounts loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error reading accounts.csv: "
                    + e.getMessage());
            return;
        }
    }

    // =================================
    // MAIN METHOD
    // =================================

    public static void main(String[] args) {

        Bank bank = new Bank("National Bank");

        loadData(bank);

        System.out.println("\n================================");
        System.out.println("       LOADED BANK DATA");
        System.out.println("================================");

        System.out.println(bank);

        System.out.println("\nTotal Bank Balance: "
                + bank.totalAmount());

        System.out.println("\nProgram Finished Successfully!");
    }
}
