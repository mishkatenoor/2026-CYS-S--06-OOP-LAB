
    public class Account {
        private String number;
        private float amount;
        private Client ACholder;

        private static int count = 1000;

        public Account(float amount, Client holder) {
            this.number = "A" + (++count);
            this.amount = amount;
            this.ACholder = holder;
        }

        // Constructor for loading existing accounts
        public Account(String number, float amount, Client holder) {
            this.number = number;
            this.amount = amount;
            this.ACholder = holder;
        }

        public String getNumber() {
            return number;
        }

        public void setNumber(String number) {
            this.number = number;
        }

        public float getAmount() {
            return amount;
        }

        public void setAmount(float amount) {
            this.amount = amount;
        }

        public Client getACholder() {
            return ACholder;
        }

        public void setACholder(Client holder) {
            this.ACholder = holder;
        }

        public static int getCount() {
            return count;
        }

        public float deposit(float amount) {
            if (amount > 0) {
                this.amount += amount;
            } else {
                System.out.println("Invalid deposit amount!");
            }
            return this.amount;
        }

        public float withdraw(float amount) {
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount!");
            } else if (amount > this.amount) {
                System.out.println("Insufficient balance!");
            } else {
                this.amount -= amount;
            }
            return this.amount;
        }

        @Override
        public String toString() {
            return "\nAccount Number: " + number +
                    "\nBalance: " + amount +
                    "\nAccount Holder: " +
                    (ACholder != null ?
                            ACholder.getPersonDetails().getName() : "None");
        }
    }


