package controller;

import model.Account;

import java.util.ArrayList;
import java.util.List;

/**
 * Lop AccountController - quan ly danh sach Account (add/edit/remove/search).
 * Lam viec voi kieu Account (lop cha) nen co the chua ca SavingAccount va CurrentAccount.
 */
public class AccountController {

    private List<Account> accountList;

    public AccountController() {
        this.accountList = new ArrayList<>();
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    /**
     * Them moi tai khoan vao danh sach.
     */
    public boolean addAccount(Account account) {
        if (account == null) {
            return false;
        }
        if (searchAccountByNumber(account.getNumber()) != null) {
            System.out.println("Account so " + account.getNumber() + " da ton tai.");
            return false;
        }
        accountList.add(account);
        return true;
    }

    /**
     * Sua mo ta / so du cua mot tai khoan (theo so tai khoan).
     */
    public boolean editAccount(String number, String newDescription) {
        Account a = searchAccountByNumber(number);
        if (a == null) {
            System.out.println("Khong tim thay account so " + number);
            return false;
        }
        if (newDescription != null && !newDescription.isEmpty()) {
            a.setDescription(newDescription);
        }
        return true;
    }

    /**
     * Xoa tai khoan theo so tai khoan.
     */
    public boolean removeAccount(String number) {
        Account a = searchAccountByNumber(number);
        if (a == null) {
            System.out.println("Khong tim thay account so " + number);
            return false;
        }
        accountList.remove(a);
        return true;
    }

    /**
     * Tim tai khoan theo so tai khoan, tra ve null neu khong co.
     */
    public Account searchAccountByNumber(String number) {
        if (number == null) {
            return null;
        }
        for (Account a : accountList) {
            if (number.equals(a.getNumber())) {
                return a;
            }
        }
        return null;
    }

    public void printAllAccounts() {
        if (accountList.isEmpty()) {
            System.out.println("Danh sach tai khoan dang rong.");
            return;
        }
        for (Account a : accountList) {
            a.viewAccount();
            System.out.println("------------------------");
        }
    }
}
