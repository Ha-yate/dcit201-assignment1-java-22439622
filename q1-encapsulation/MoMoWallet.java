// Mohammed Mubarak Abdul-Nasir, 22439622, Question 1 - Encapsulation
public class MoMoWallet {
    private final String ownerName;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;
    private final String phoneNumber;

//constructors.
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        boolean validPhone = phoneNumber.length() == 10 && phoneNumber.charAt(0) == '0';
        if (validPhone) {
            for (int i = 0; i < phoneNumber.length(); i++) {
                if (!Character.isDigit(phoneNumber.charAt(i))) {
                    validPhone = false;
                    break;
                }
            }
        }
        if (!validPhone) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        boolean validPin = pin.length() == 4;
        if (validPin) {
            for (int i = 0; i < pin.length(); i++) {
                if (!Character.isDigit(pin.charAt(i))) {
                    validPin = false;
                    break;
                }
            }
        }
        if (!validPin) {
            throw new IllegalArgumentException("Invalid PIN");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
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
        if (!pin.equals(this.pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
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
        if (to == null) return false;
        if (to == this) return false;
        if (!withdraw(amount, pin)) return false;
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!oldPin.equals(this.pin)) return false;
        if (newPin.length() != 4) return false;
        for (int i = 0; i < newPin.length(); i++) {
            if (!Character.isDigit(newPin.charAt(i))) return false;
        }
        this.pin = newPin;
        return true;
    }

    //getters and setters
    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }
    public String getMaskedPhone() {
        String firstPart = phoneNumber.substring(0, 3);
        String lastPart = phoneNumber.substring(phoneNumber.length() - 3);
        return firstPart + "****" + lastPart;
    }
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

}
