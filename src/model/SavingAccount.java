package model;

/**
 * Tai khoan tiet kiem co them lai suat (interest).
 */
public class SavingAccount extends Account {

    private String accountTitle;
    private String status; // ACTIVE, INACTIVE, CLOSED
    private double interest; // % lai suat nam

    public SavingAccount() {
        super();
    }

    public SavingAccount(String number, double balance, String description, Customer owner,
                          String accountTitle, String status, double interest) {
        super(number, balance, description, owner);
        this.accountTitle = accountTitle;
        this.status = status;
        this.interest = interest;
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

    public double getInterest() {
        return interest;
    }

    public void setInterest(double interest) {
        this.interest = interest;
    }

    /**
     * Tinh tien lai dua tren so du hien tai va % lai suat.
     */
    public double calculateInterest() {
        return getBalance() * (interest / 100.0);
    }

    @Override
    public void viewAccount() {
        System.out.println("---- SAVING ACCOUNT ----");
        System.out.println("So tai khoan : " + getNumber());
        System.out.println("Ten tai khoan: " + accountTitle);
        System.out.println("Chu so huu   : " + (getOwner() != null ? getOwner().getName() : "N/A"));
        System.out.println("So du        : " + getBalance());
        System.out.println("Lai suat     : " + interest + "%");
        System.out.println("Trang thai   : " + status);
        System.out.println("Mo ta        : " + getDescription());
    }
}
