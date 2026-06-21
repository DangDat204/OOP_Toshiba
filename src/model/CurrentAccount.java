package model;

/**
 * Lop CurrentAccount - ke thua tu Account.
 * Tai khoan thanh toan, co them han muc thau chi (overdraftLimit).
 */
public class CurrentAccount extends Account {

    private String accountTitle;
    private String status; // ACTIVE, INACTIVE, CLOSED
    private double overdraftLimit;

    public CurrentAccount() {
        super();
    }

    public CurrentAccount(String number, double balance, String description, Customer owner,
                           String accountTitle, String status, double overdraftLimit) {
        super(number, balance, description, owner);
        this.accountTitle = accountTitle;
        this.status = status;
        this.overdraftLimit = overdraftLimit;
    }

  
    public String getAccountTitle() {
        return accountTitle;
    }

    public void setAccountTitle(String accountTitle) {
        this.accountTitle = accountTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    /**
     * Override withdraw: CurrentAccount duoc phep rut vuot so du
     * trong gioi han overdraftLimit.
     */
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien rut phai lon hon 0.");
            return false;
        }
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("Vuot han muc thau chi cho phep.");
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public void viewAccount() {
        System.out.println("---- CURRENT ACCOUNT ----");
        System.out.println("So tai khoan   : " + getNumber());
        System.out.println("Ten tai khoan  : " + accountTitle);
        System.out.println("Chu so huu     : " + (getOwner() != null ? getOwner().getName() : "N/A"));
        System.out.println("So du          : " + getBalance());
        System.out.println("Han muc thau chi: " + overdraftLimit);
        System.out.println("Trang thai     : " + status);
        System.out.println("Mo ta          : " + getDescription());
    }
}
