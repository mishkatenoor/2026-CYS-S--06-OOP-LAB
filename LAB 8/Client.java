
import java.util.ArrayList;

    public class Client {
        private String id;
        private Person PersonDetails;
        private ArrayList<Account> AcList;

        private static int count = 0;

        public Client(Person p) {
            this.id = "C" + (++count);
            this.PersonDetails = p;
            this.AcList = new ArrayList<>();
        }

        // Constructor for loading existing clients
        public Client(String id, Person p) {
            this.id = id;
            this.PersonDetails = p;
            this.AcList = new ArrayList<>();
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Person getPersonDetails() {
            return PersonDetails;
        }

        public void setPersonDetails(Person p) {
            this.PersonDetails = p;
        }

        public ArrayList<Account> getAcList() {
            return AcList;
        }

        public void setAcList(ArrayList<Account> list) {
            this.AcList = list;
        }

        public static int getCount() {
            return count;
        }

        public void addAccount(Account a) {
            if (a != null && a.getACholder() == this) {
                if (!AcList.contains(a)) {
                    AcList.add(a);
                }
            }
        }

        public float totalAmount() {
            float total = 0;

            for (Account a : AcList) {
                total += a.getAmount();
            }

            return total;
        }

        public void withdraw(float amount, String accNo) {
            Account a = findAccount(accNo);

            if (a != null) {
                a.withdraw(amount);
            } else {
                System.out.println("Account not found!");
            }
        }

        public void deposit(float amount, String accNo) {
            Account a = findAccount(accNo);

            if (a != null) {
                a.deposit(amount);
            } else {
                System.out.println("Account not found!");
            }
        }

        public Account findAccount(String accNo) {
            for (Account a : AcList) {
                if (a.getNumber().equals(accNo)) {
                    return a;
                }
            }

            return null;
        }

        @Override
        public String toString() {
            String result = "\nClient ID: " + id +
                    "\n" + PersonDetails +
                    "\nAccounts:";

            for (Account a : AcList) {
                result += "\nAccount ID: " + a.getNumber()
                        + " | Amount: " + a.getAmount();
            }

            result += "\nTotal Balance: " + totalAmount();

            return result;
        }
    }


