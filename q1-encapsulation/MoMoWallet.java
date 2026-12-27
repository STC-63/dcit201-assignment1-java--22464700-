// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q1-Encapsulation

 public class MoMoWallet { 
    public static final double DAILY_LIMIT = 5000.00;

    private String ownername;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownername, String phoneNumber, String pin) {
        if (phoneNumber == null|| !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number. It must be a 10-digit number.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN. It must be a 4-digit number.");
        }
        this.ownername = ownername;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

        public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

        public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        pin = newPin;
        return true;
    } 

        public String getOwnerName() {
        return ownername;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownername + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
} 