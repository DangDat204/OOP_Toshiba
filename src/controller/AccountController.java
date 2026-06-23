package controller;

import model.Account;

import java.util.ArrayList;
import java.util.List;

public class AccountController {

    private List<Account> accountList;

    public AccountController() {
        this.accountList = new ArrayList<>();
    }

    public List<Account> getAccountList() {
        return accountList;
    }

  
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

    public boolean removeAccount(String number) {
        Account a = searchAccountByNumber(number);
        if (a == null) {
            System.out.println("Khong tim thay account so " + number);
            return false;
        }
        accountList.remove(a);
        return true;
    }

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
