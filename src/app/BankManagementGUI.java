package app;

import controller.AccountController;
import controller.CustomerController;
import model.Account;
import model.Bank;
import model.CurrentAccount;
import model.Customer;
import model.SavingAccount;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Giao dien do hoa bang Java Swing cho he thong quan ly ngan hang.
 * Thuc hien yeu cau: Mo tai khoan, tim kiem, nap/rut tien, kiem tra so du.
 */
public class BankManagementGUI extends JFrame {

    private Bank bank;
    private CustomerController customerController;
    private AccountController accountController;

    private JPanel mainPanel;
    private JTextArea infoArea;
    private JTable customerTable;
    private JTable accountTable;

    public BankManagementGUI() {
        // Khoi tao du lieu
        bank = new Bank(1, "ACB Demo Bank", "123 Nguyen Trai, Ha Noi");
        customerController = new CustomerController();
        accountController = new AccountController();
        seedSampleData();

        // Tao frame
        setTitle(bank.getName() + " - Quan Ly He Thong");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Tao giao dien chinh
        createGUI();

        setVisible(true);
    }

    private void createGUI() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Thanh tren - Tieu de va thong tin ngan hang
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Thanh giua - Tab hoac split panel
        JTabbedPane tabbedPane = createTabbedPane();
        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        // Thanh duoi - Nut thoat
        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(bank.getName());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel infoLabel = new JLabel(
                "<html><b>Dia chi:</b> " + bank.getAddress() +
                        "<br><b>Ma ngan hang:</b> " + bank.getCode() + "</html>");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(Color.WHITE);

        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(infoLabel, BorderLayout.EAST);

        return panel;
    }

    private JTabbedPane createTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Tab 1: Quan ly khach hang va tai khoan
        JPanel operationsPanel = createOperationsPanel();
        tabbedPane.addTab("Quan Ly", operationsPanel);

        // Tab 2: Hien thi danh sach khach hang
        JPanel customersPanel = createCustomersPanel();
        tabbedPane.addTab("Danh Sach Khach Hang", customersPanel);

        // Tab 3: Hien thi danh sach tai khoan
        JPanel accountsPanel = createAccountsPanel();
        tabbedPane.addTab("Danh Sach Tai Khoan", accountsPanel);

        return tabbedPane;
    }

    private JPanel createOperationsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Thanh trai - Button
        JPanel buttonPanel = new JPanel(new GridLayout(8, 1, 0, 10));
        buttonPanel.setPreferredSize(new Dimension(250, 0));

        JButton openAccountBtn = createButton("Mo Tai Khoan Moi", e -> openNewAccount());
        JButton searchAccountBtn = createButton("Tim Kiem Tai Khoan", e -> searchAccount());
        JButton depositBtn = createButton("Nap Tien", e -> depositMoney());
        JButton withdrawBtn = createButton("Rut Tien", e -> withdrawMoney());
        JButton checkBalanceBtn = createButton("Kiem Tra So Du", e -> checkBalance());
        JButton removeAccountBtn = createButton("Xoa Tai Khoan", e -> removeAccount());
        JButton clearBtn = createButton("Xoa Thong Tin", e -> infoArea.setText(""));

        buttonPanel.add(openAccountBtn);
        buttonPanel.add(searchAccountBtn);
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(checkBalanceBtn);
        buttonPanel.add(removeAccountBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(Box.createVerticalGlue());

        // Thanh phai - Hien thi ket qua
        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(infoArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Ket Qua"));

        panel.add(buttonPanel, BorderLayout.WEST);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCustomersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tao bang hien thi khach hang
        String[] columnNames = {"ID", "Ho Ten", "Email", "Dien Thoai", "Username", "Dia Chi", "So The"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        customerTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(customerTable);

        // Nut refresh
        JPanel buttonPanel = new JPanel();
        JButton refreshBtn = new JButton("Lam Moi");
        refreshBtn.addActionListener(e -> updateCustomerTable(tableModel));
        buttonPanel.add(refreshBtn);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        updateCustomerTable(tableModel);

        return panel;
    }

    private JPanel createAccountsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Tao bang hien thi tai khoan
        String[] columnNames = {"So Tai Khoan", "So Du", "Mo Ta", "Chu The", "Loai", "Trang Thai"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        accountTable = new JTable(tableModel);
        accountTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        accountTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(accountTable);

        // Nut refresh
        JPanel buttonPanel = new JPanel();
        JButton refreshBtn = new JButton("Lam Moi");
        refreshBtn.addActionListener(e -> updateAccountTable(tableModel));
        buttonPanel.add(refreshBtn);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        updateAccountTable(tableModel);

        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton exitBtn = new JButton("Thoat");
        exitBtn.addActionListener(e -> System.exit(0));
        panel.add(exitBtn);
        return panel;
    }

    private JButton createButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(new Color(41, 128, 185));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setActionCommand(text);
        button.addActionListener(listener);
        return button;
    }

    // ===== Cac chuc nang chinh =====

    private void openNewAccount() {
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField customerNameField = new JTextField();
        JTextField customerEmailField = new JTextField();
        JTextField customerPhoneField = new JTextField();
        JTextField customerUsernameField = new JTextField();
        JTextField customerAddressField = new JTextField();
        JTextField customerCardNoField = new JTextField();
        JTextField accountNumberField = new JTextField();
        JComboBox<String> accountTypeCombo = new JComboBox<>(new String[]{"Saving", "Current"});
        JTextField initialBalanceField = new JTextField();
        JTextField accountDescField = new JTextField();

        panel.add(new JLabel("Ho Ten Khach Hang:"));
        panel.add(customerNameField);
        panel.add(new JLabel("Email:"));
        panel.add(customerEmailField);
        panel.add(new JLabel("Dien Thoai:"));
        panel.add(customerPhoneField);
        panel.add(new JLabel("Username:"));
        panel.add(customerUsernameField);
        panel.add(new JLabel("Dia Chi:"));
        panel.add(customerAddressField);
        panel.add(new JLabel("So The:"));
        panel.add(customerCardNoField);
        panel.add(new JLabel("So Tai Khoan:"));
        panel.add(accountNumberField);
        panel.add(new JLabel("Loai Tai Khoan:"));
        panel.add(accountTypeCombo);

        int result = JOptionPane.showConfirmDialog(this, panel, "Mo Tai Khoan Moi",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = customerNameField.getText().trim();
                String email = customerEmailField.getText().trim();
                String phone = customerPhoneField.getText().trim();
                String username = customerUsernameField.getText().trim();
                String address = customerAddressField.getText().trim();
                String cardNo = customerCardNoField.getText().trim();
                String accountNumber = accountNumberField.getText().trim();
                String accountType = (String) accountTypeCombo.getSelectedItem();

                if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || accountNumber.isEmpty()) {
                    infoArea.setText("Loi: Vui long nhap day du thong tin!");
                    return;
                }

                // Tao khach hang moi
                int customerId = customerController.getCustomerList().size() + 1;
                Customer customer = new Customer(customerId, name, email, phone, username, address, cardNo);

                // Tao tai khoan
                Account account;
                if ("Saving".equals(accountType)) {
                    account = new SavingAccount(accountNumber, 0, "Tai khoan tiet kiem", customer,
                            "SAVING", "ACTIVE", 5.0);
                } else {
                    account = new CurrentAccount(accountNumber, 0, "Tai khoan hien tai", customer,
                            "CURRENT", "ACTIVE", 5000000); // han muc thau chi 5 trieu
                }

                // Them vao danh sach
                if (customerController.addCustomer(customer) && accountController.addAccount(account)) {
                    customer.addAccount(account);
                    infoArea.setText("Tao tai khoan thanh cong!\n\n" +
                            "Khach hang: " + name + "\n" +
                            "Email: " + email + "\n" +
                            "So tai khoan: " + accountNumber + "\n" +
                            "Loai: " + accountType + "\n" +
                            "So du ban dau: 0");
                } else {
                    infoArea.setText("Loi: Tai khoan hoac khach hang da ton tai!");
                }
            } catch (Exception ex) {
                infoArea.setText("Loi: " + ex.getMessage());
            }
        }
    }

    private void searchAccount() {
        String accountNumber = JOptionPane.showInputDialog(this, "Nhap so tai khoan can tim:");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return;
        }

        Account account = accountController.searchAccountByNumber(accountNumber.trim());
        if (account != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("====== THONG TIN TAI KHOAN ======\n");
            sb.append("So tai khoan: ").append(account.getNumber()).append("\n");
            sb.append("So du: ").append(String.format("%.2f", account.getBalance())).append("\n");
            sb.append("Mo ta: ").append(account.getDescription()).append("\n");
            sb.append("Chu tai khoan: ").append(account.getOwner().getName()).append("\n");
            sb.append("Email: ").append(account.getOwner().getEmail()).append("\n");
            sb.append("Dien thoai: ").append(account.getOwner().getPhoneNo()).append("\n");

            if (account instanceof SavingAccount) {
                SavingAccount sa = (SavingAccount) account;
                sb.append("\nLoai: Tai khoan tiet kiem\n");
                sb.append("Lai suat: ").append(sa.getInterest()).append("%\n");
            } else if (account instanceof CurrentAccount) {
                sb.append("\nLoai: Tai khoan hien tai\n");
            }

            infoArea.setText(sb.toString());
        } else {
            infoArea.setText("Khong tim thay tai khoan so: " + accountNumber);
        }
    }

    private void depositMoney() {
        String accountNumber = JOptionPane.showInputDialog(this, "Nhap so tai khoan:");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return;
        }

        Account account = accountController.searchAccountByNumber(accountNumber.trim());
        if (account == null) {
            infoArea.setText("Loi: Khong tim thay tai khoan!");
            return;
        }

        String amountStr = JOptionPane.showInputDialog(this, "Nhap so tien can nap:");
        try {
            double amount = Double.parseDouble(amountStr);
            if (account.deposit(amount)) {
                infoArea.setText("Nap tien thanh cong!\n\n" +
                        "So tai khoan: " + account.getNumber() + "\n" +
                        "So tien nap: " + String.format("%.2f", amount) + "\n" +
                        "So du sau giao dich: " + String.format("%.2f", account.getBalance()));
            } else {
                infoArea.setText("Loi: Khong the nap tien!");
            }
        } catch (NumberFormatException ex) {
            infoArea.setText("Loi: So tien khong hop le!");
        }
    }

    private void withdrawMoney() {
        String accountNumber = JOptionPane.showInputDialog(this, "Nhap so tai khoan:");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return;
        }

        Account account = accountController.searchAccountByNumber(accountNumber.trim());
        if (account == null) {
            infoArea.setText("Loi: Khong tim thay tai khoan!");
            return;
        }

        String amountStr = JOptionPane.showInputDialog(this, "Nhap so tien can rut:");
        try {
            double amount = Double.parseDouble(amountStr);
            if (account.withdraw(amount)) {
                infoArea.setText("Rut tien thanh cong!\n\n" +
                        "So tai khoan: " + account.getNumber() + "\n" +
                        "So tien rut: " + String.format("%.2f", amount) + "\n" +
                        "So du sau giao dich: " + String.format("%.2f", account.getBalance()));
            } else {
                infoArea.setText("Loi: So du khong du de rut hoac so tien khong hop le!");
            }
        } catch (NumberFormatException ex) {
            infoArea.setText("Loi: So tien khong hop le!");
        }
    }

    private void checkBalance() {
        String accountNumber = JOptionPane.showInputDialog(this, "Nhap so tai khoan:");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return;
        }

        Account account = accountController.searchAccountByNumber(accountNumber.trim());
        if (account != null) {
            infoArea.setText("====== KET QUA KIEM TRA ======\n\n" +
                    "So tai khoan: " + account.getNumber() + "\n" +
                    "So du hien tai: " + String.format("%.2f", account.checkBalance()) + " VND\n" +
                    "Chu tai khoan: " + account.getOwner().getName());
        } else {
            infoArea.setText("Khong tim thay tai khoan so: " + accountNumber);
        }
    }

    private void removeAccount() {
        String accountNumber = JOptionPane.showInputDialog(this, "Nhap so tai khoan can xoa:");
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Ban chac chan muon xoa tai khoan: " + accountNumber + "?",
                "Xac Nhan Xoa", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (accountController.removeAccount(accountNumber.trim())) {
                infoArea.setText("Xoa tai khoan thanh cong!");
            } else {
                infoArea.setText("Loi: Khong the xoa tai khoan!");
            }
        }
    }

    // ===== Cap nhat giao dien =====

    private void updateCustomerTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Customer> customers = customerController.getCustomerList();
        for (Customer c : customers) {
            Object[] row = {
                    c.getId(),
                    c.getName(),
                    c.getEmail(),
                    c.getPhoneNo(),
                    c.getUsername(),
                    c.getAddress(),
                    c.getCardNo()
            };
            tableModel.addRow(row);
        }
    }

    private void updateAccountTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Account> accounts = accountController.getAccountList();
        for (Account a : accounts) {
            String type = a instanceof SavingAccount ? "Tiet kiem" : "Hien tai";
            String status = a instanceof SavingAccount ?
                    ((SavingAccount) a).getStatus() :
                    ((CurrentAccount) a).getStatus();
            Object[] row = {
                    a.getNumber(),
                    String.format("%.2f", a.getBalance()),
                    a.getDescription(),
                    a.getOwner().getName(),
                    type,
                    status
            };
            tableModel.addRow(row);
        }
    }

    private void seedSampleData() {
        // Khach hang 1
        Customer c1 = new Customer(1, "Nguyen Van A", "a@gmail.com", "0901111111",
                "vana", "Ha Noi", "1234-5678");
        customerController.addCustomer(c1);

        SavingAccount sa1 = new SavingAccount("SV001", 5000000, "Tai khoan tiet kiem cua A",
                c1, "SAVING", "ACTIVE", 5.0);
        c1.addAccount(sa1);
        accountController.addAccount(sa1);

        CurrentAccount ca1 = new CurrentAccount("CT001", 2000000, "Tai khoan hien tai cua A",
                c1, "CURRENT", "ACTIVE", 5000000);
        c1.addAccount(ca1);
        accountController.addAccount(ca1);

        // Khach hang 2
        Customer c2 = new Customer(2, "Tran Thi B", "b@gmail.com", "0902222222",
                "tranb", "TP HCM", "1234-5679");
        customerController.addCustomer(c2);

        SavingAccount sa2 = new SavingAccount("SV002", 10000000, "Tai khoan tiet kiem cua B",
                c2, "SAVING", "ACTIVE", 5.5);
        c2.addAccount(sa2);
        accountController.addAccount(sa2);

        // Khach hang 3
        Customer c3 = new Customer(3, "Le Van C", "c@gmail.com", "0903333333",
                "levanc", "Da Nang", "1234-5680");
        customerController.addCustomer(c3);

        CurrentAccount ca3 = new CurrentAccount("CT002", 3500000, "Tai khoan hien tai cua C",
                c3, "CURRENT", "ACTIVE", 5000000);
        c3.addAccount(ca3);
        accountController.addAccount(ca3);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankManagementGUI());
    }
}
