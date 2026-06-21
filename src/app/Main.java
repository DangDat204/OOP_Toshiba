package app;

import controller.AccountController;
import controller.CustomerController;
import model.Account;
import model.Bank;
import model.CurrentAccount;
import model.Customer;
import model.SavingAccount;

import java.util.List;
import java.util.Scanner;

/**
 * Lop Demo (Main) - mo phong kich ban su dung he thong qua menu console:
 *  - Mo tai khoan cho khach hang, them tai khoan vao danh sach
 *  - Tim kiem tai khoan trong danh sach
 *  - Nap tien vao mot tai khoan
 *  - Rut tien tu mot tai khoan
 *  - Kiem tra (hien thi) so du cua mot tai khoan
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final Bank bank = new Bank(1, "ACB Demo Bank", "123 Nguyen Trai, Ha Noi");
    private static final CustomerController customerController = new CustomerController();
    private static final AccountController accountController = new AccountController();

    public static void main(String[] args) {
        seedSampleData();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    openAccountForCustomer();
                    break;
                case "2":
                    searchAccount();
                    break;
                case "3":
                    depositToAccount();
                    break;
                case "4":
                    withdrawFromAccount();
                    break;
                case "5":
                    checkBalance();
                    break;
                case "6":
                    customerController.printAllCustomers();
                    break;
                case "7":
                    accountController.printAllAccounts();
                    break;
                case "8":
                    removeAccount();
                    break;
                case "0":
                    running = false;
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long thu lai.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== " + bank.getName() + " ==========");
        System.out.println("1. Mo tai khoan moi cho khach hang");
        System.out.println("2. Tim kiem tai khoan");
        System.out.println("3. Nap tien vao tai khoan");
        System.out.println("4. Rut tien tu tai khoan");
        System.out.println("5. Kiem tra so du tai khoan");
        System.out.println("6. Hien thi danh sach khach hang");
        System.out.println("7. Hien thi danh sach tai khoan");
        System.out.println("8. Xoa mot tai khoan");
        System.out.println("0. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    /**
     * Tao mot vai du lieu mau de demo nhanh
     */
    private static void seedSampleData() {
        Customer c1 = new Customer(1, "Nguyen Van A", "a@gmail.com", "0901111111",
                "vana", "Ha Noi", "1234-5678");
        customerController.addCustomer(c1);

        SavingAccount sa = new SavingAccount("SV001", 1000000, "Tai khoan tiet kiem cua A",
                c1, "A SAVINGS", "ACTIVE", 5.0);
        c1.addAccount(sa);
        accountController.addAccount(sa);
    }

    // 1. Mo tai khoan cho khach hang, them tai khoan vao danh sach
    private static void openAccountForCustomer() {
        System.out.println("--- Mo tai khoan moi ---");
        System.out.print("Nhap ID khach hang (so nguyen): ");
        int id = readInt();
        Customer customer = customerController.searchCustomerById(id);

        if (customer == null) {
            System.out.println("Khach hang chua ton tai, tao khach hang moi.");
            System.out.print("Ho ten: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("So dien thoai: ");
            String phone = sc.nextLine();
            System.out.print("Username: ");
            String username = sc.nextLine();
            System.out.print("Dia chi: ");
            String address = sc.nextLine();
            System.out.print("So the (cardNo): ");
            String cardNo = sc.nextLine();
            customer = new Customer(id, name, email, phone, username, address, cardNo);
            customerController.addCustomer(customer);
        }

        System.out.print("Loai tai khoan (1=Saving, 2=Current): ");
        String type = sc.nextLine().trim();
        System.out.print("So tai khoan (vd: ACC001): ");
        String number = sc.nextLine();
        System.out.print("So du ban dau: ");
        double balance = readDouble();
        System.out.print("Mo ta: ");
        String desc = sc.nextLine();

        Account account;
        if ("2".equals(type)) {
            System.out.print("Han muc thau chi: ");
            double overdraft = readDouble();
            account = new CurrentAccount(number, balance, desc, customer,
                    customer.getName() + " - Current", "ACTIVE", overdraft);
        } else {
            System.out.print("Lai suat (%): ");
            double interest = readDouble();
            account = new SavingAccount(number, balance, desc, customer,
                    customer.getName() + " - Saving", "ACTIVE", interest);
        }

        boolean ok = accountController.addAccount(account);
        if (ok) {
            customer.addAccount(account);
            System.out.println("Mo tai khoan thanh cong!");
            account.viewAccount();
        } else {
            System.out.println("Mo tai khoan khong thanh cong (so tai khoan da ton tai?).");
        }
    }

    // 2. Tim kiem tai khoan tu danh sach
    private static void searchAccount() {
        System.out.print("Nhap so tai khoan can tim: ");
        String number = sc.nextLine();
        Account account = accountController.searchAccountByNumber(number);
        if (account == null) {
            System.out.println("Khong tim thay tai khoan so " + number);
        } else {
            account.viewAccount();
        }
    }

    // 3. Nap tien cho mot tai khoan
    private static void depositToAccount() {
        System.out.print("Nhap so tai khoan: ");
        String number = sc.nextLine();
        Account account = accountController.searchAccountByNumber(number);
        if (account == null) {
            System.out.println("Khong tim thay tai khoan so " + number);
            return;
        }
        System.out.print("So tien muon nap: ");
        double amount = readDouble();
        boolean ok = account.deposit(amount);
        if (ok) {
            System.out.println("Nap tien thanh cong. So du moi: " + account.checkBalance());
        }
    }

    // 4. Rut tien tu mot tai khoan
    private static void withdrawFromAccount() {
        System.out.print("Nhap so tai khoan: ");
        String number = sc.nextLine();
        Account account = accountController.searchAccountByNumber(number);
        if (account == null) {
            System.out.println("Khong tim thay tai khoan so " + number);
            return;
        }
        System.out.print("So tien muon rut: ");
        double amount = readDouble();
        boolean ok = account.withdraw(amount);
        if (ok) {
            System.out.println("Rut tien thanh cong. So du moi: " + account.checkBalance());
        }
    }

    // 5. Kiem tra (hien thi) so du cua mot tai khoan
    private static void checkBalance() {
        System.out.print("Nhap so tai khoan: ");
        String number = sc.nextLine();
        Account account = accountController.searchAccountByNumber(number);
        if (account == null) {
            System.out.println("Khong tim thay tai khoan so " + number);
            return;
        }
        System.out.println("So du hien tai cua tai khoan " + number + " la: " + account.checkBalance());
    }

    // 8. Xoa mot tai khoan khoi danh sach
    private static void removeAccount() {
        System.out.print("Nhap so tai khoan can xoa: ");
        String number = sc.nextLine();
        boolean ok = accountController.removeAccount(number);
        if (ok) {
            System.out.println("Da xoa tai khoan " + number);
        }
    }

    // ===== Helper doc input an toan =====
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui long nhap mot so nguyen hop le: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui long nhap mot so hop le: ");
            }
        }
    }
}
