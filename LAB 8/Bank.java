
import java.util.ArrayList;

    public class Bank {
        private String name;
        private ArrayList<Client> ClList;
        private ArrayList<Account> AcList;

        public Bank(String name) {
            this.name = name;
            ClList = new ArrayList<>();
            AcList = new ArrayList<>();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public ArrayList<Client> getClList() {
            return ClList;
        }

        public void setClList(ArrayList<Client> list) {
            ClList = list;
        }

        public ArrayList<Account> getAcList() {
            return AcList;
        }

        public void setAcList(ArrayList<Account> list) {
            AcList = list;
        }

        // Add new client
        public Client addClient(Person p) {
            Client c = new Client(p);
            ClList.add(c);
            return c;
        }

        // Add account to bank and client
        public Account addAccount(String id, float amount, Client c) {
            if (c == null || !ClList.contains(c)) {
                System.out.println("Client does not belong to this bank!");
                return null;
            }

            Account a = new Account(id, amount, c);

            AcList.add(a);
            c.addAccount(a);

            return a;
        }

        // Search account
        public Account searchAccount(String id) {
            for (Account a : AcList) {
                if (a.getNumber().equals(id)) {
                    return a;
                }
            }

            return null;
        }

        // Remove client and all their bank accounts
        public boolean removeClient(String id) {
            Client c = null;

            for (Client client : ClList) {
                if (client.getId().equals(id)) {
                    c = client;
                    break;
                }
            }

            if (c == null) {
                return false;
            }

            ArrayList<Account> accounts = c.getAcList();

            for (Account a : accounts) {
                AcList.remove(a);
            }

            accounts.clear();
            ClList.remove(c);

            return true;
        }

        // Total amount of all bank accounts
        public float totalAmount() {
            float total = 0;

            for (Account a : AcList) {
                total += a.getAmount();
            }

            return total;
        }

        // Search customer using CNIC
        public Client searchCustomerDetail(String CNIC) {
            for (Client c : ClList) {
                if (c.getPersonDetails().getCNIC().equals(CNIC)) {
                    return c;
                }
            }

            return null;
        }

        @Override
        public String toString() {
            String result = "\nBank Name: " + name;

            result += "\nTotal Clients: " + ClList.size();
            result += "\nTotal Accounts: " + AcList.size();

            for (Client c : ClList) {
                result += "\n" + c.toString();
            }

            result += "\nBank Total Balance: " + totalAmount();

            return result;
        }
    }


