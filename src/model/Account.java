package model;

import java.io.Serializable;


public abstract class Account implements Serializable {

    private String number;
    private double balance;
    private String description;
    private Customer owner;

    public Account() {
    }

    public Account(String number, double balance, String description, Customer owner) {
        this.number = number;
        this.balance = balance;
        this.description = description;
        this.owner = owner;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

   
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("So tien nap phai lon hon 0.");
            return false;
        }
        this.balance += amount;
        return true;
    }

   
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien rut phai lon hon 0.");
            return false;
        }
        if (amount > this.balance) {
            System.out.println("So du khong du de rut " + amount);
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public double checkBalance() {
        return this.balance;
    }

    public abstract void viewAccount();

    @Override
    public String toString() {
        return "Account{number='" + number + "', balance=" + balance + ", description='" + description + "'}";
    }
}
