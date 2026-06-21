package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Lop Customer - dai dien cho khach hang cua ngan hang.
 */
public class Customer implements Serializable {

    private int id;
    private String name;
    private String email;
    private String phoneNo;
    private String username;
    private String address;
    private String cardNo;

    // Danh sach cac tai khoan ma khach hang nay so huu (1 Customer - nhieu Account)
    private List<Account> accounts;

    public Customer() {
        this.accounts = new ArrayList<>();
    }

    public Customer(int id, String name, String email, String phoneNo, String username, String address, String cardNo) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.username = username;
        this.address = address;
        this.cardNo = cardNo;
        this.accounts = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void removeAccount(Account account) {
        this.accounts.remove(account);
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', email='" + email
                + "', phoneNo='" + phoneNo + "', username='" + username
                + "', address='" + address + "', cardNo='" + cardNo + "'}";
    }
}
