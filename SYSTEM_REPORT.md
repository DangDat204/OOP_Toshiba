
## 🏗️ Kiến Trúc Hệ Thống

### Mô Hình MVC (Model-View-Controller)

```
┌─────────────────────────────────────────┐
│   Giao Diện (View)                      │
│   BankManagementGUI (Swing)             │
│   - Tab Quản Lý                         │
│   - Tab Danh Sách Khách Hàng            │
│   - Tab Danh Sách Tài Khoản             │
└─────────────────────────────────────────┘
              ↓ ↑
┌─────────────────────────────────────────┐
│   Bộ Điều Khiển (Controller)            │
│   - AccountController                   │
│   - CustomerController                  │
└─────────────────────────────────────────┘
              ↓ ↑
┌─────────────────────────────────────────┐
│   Mô Hình Dữ Liệu (Model)               │
│   - Bank                                │
│   - Customer                            │
│   - Account (SavingAccount, etc.)       │
└─────────────────────────────────────────┘
```

### Cấu Trúc Thư Mục
```
bank-management/
├── src/
│   ├── app/
│   │   ├── Main.java                    (Ứng dụng Console - cũ)
│   │   └── BankManagementGUI.java       (Giao diện Swing - mới)
│   ├── controller/
│   │   ├── AccountController.java       (Quản lý Tài Khoản)
│   │   └── CustomerController.java      (Quản lý Khách Hàng)
│   └── model/
│       ├── Bank.java                    (Thông tin Ngân Hàng)
│       ├── Customer.java                (Thông tin Khách Hàng)
│       ├── Account.java                 (Lớp Cha - Tài Khoản)
│       ├── SavingAccount.java           (Tài Khoản Tiết Kiệm)
│       └── CurrentAccount.java          (Tài Khoản Thanh Toán)
└── SYSTEM_REPORT.md                     (Báo cáo này)
```

---

## 📦 Các Lớp Chính

### 1️⃣ **Bank.java** - Thông Tin Ngân Hàng
```java
public class Bank implements Serializable {
    private int code;           // Mã ngân hàng
    private String name;        // Tên ngân hàng
    private String address;     // Địa chỉ
}
```
**Chức Năng:** Lưu trữ thông tin cơ bản của ngân hàng (mã, tên, địa chỉ)

---

### 2️⃣ **Customer.java** - Thông Tin Khách Hàng
```java
public class Customer implements Serializable {
    private int id;                     // ID khách hàng (duy nhất)
    private String name;                // Họ tên
    private String email;               // Email
    private String phoneNo;             // Số điện thoại
    private String username;            // Tên đăng nhập
    private String address;             // Địa chỉ
    private String cardNo;              // Số thẻ CCCD/CMND
    private List<Account> accounts;     // Danh sách tài khoản sở hữu
}
```
**Chức Năng:** 
- Lưu trữ thông tin cá nhân của khách hàng
- Quản lý danh sách tài khoản của khách hàng (1 khách hàng - nhiều tài khoản)
- Hỗ trợ thêm/xóa tài khoản

---

### 3️⃣ **Account.java** - Lớp Tài Khoản (Abstract)
```java
public abstract class Account implements Serializable {
    private String number;              // Số tài khoản (duy nhất)
    private double balance;             // Số dư tài khoản
    private String description;         // Mô tả tài khoản
    private Customer owner;             // Chủ tài khoản
}
```
**Chức Năng Chính:**
- `deposit(double amount)` - Nạp tiền vào tài khoản
- `withdraw(double amount)` - Rút tiền từ tài khoản
- `checkBalance()` - Kiểm tra số dư
- `viewAccount()` (abstract) - Hiển thị thông tin chi tiết (do các lớp con implement)

---

### 4️⃣ **SavingAccount.java** - Tài Khoản Tiết Kiệm
```java
public class SavingAccount extends Account {
    private String accountTitle;        // Tên tài khoản
    private String status;              // Trạng thái (ACTIVE/INACTIVE/CLOSED)
    private double interest;            // Lãi suất hàng năm (%)
}
```
**Chức Năng Đặc Biệt:**
- `calculateInterest()` - Tính tiền lãi dựa vào số dư và lãi suất
- Rút tiền bình thường (không được rút quá số dư)
- Hiển thị thông tin chi tiết bao gồm lãi suất

**Ví Dụ:** Tài khoản tiết kiệm 5 triệu VND với lãi suất 5%/năm

---

### 5️⃣ **CurrentAccount.java** - Tài Khoản Thanh Toán
```java
public class CurrentAccount extends Account {
    private String accountTitle;        // Tên tài khoản
    private String status;              // Trạng thái
    private double overdraftLimit;      // Hạn mức thấu chi (VD: 5 triệu)
}
```
**Chức Năng Đặc Biệt:**
- `withdraw(double amount)` (Override) - Cho phép rút tiền vượt số dư trong giới hạn thấu chi
- Kiểm tra: `amount <= balance + overdraftLimit`
- Sử dụng cho giao dịch hàng ngày

**Ví Dụ:** Nếu số dư 2 triệu, hạn mức 5 triệu → có thể rút tối đa 7 triệu

---

### 6️⃣ **CustomerController.java** - Bộ Điều Khiển Khách Hàng
```java
public class CustomerController {
    private List<Customer> customerList;    // Danh sách tất cả khách hàng
    
    // Các phương thức chính:
    - addCustomer(Customer customer)             // Thêm khách hàng
    - editCustomer(int id, ...)                  // Sửa thông tin
    - removeCustomer(int id)                     // Xóa khách hàng
    - searchCustomerById(int id)                 // Tìm kiếm theo ID
    - printAllCustomers()                        // In tất cả khách hàng
}
```

---

### 7️⃣ **AccountController.java** - Bộ Điều Khiển Tài Khoản
```java
public class AccountController {
    private List<Account> accountList;      // Danh sách tất cả tài khoản
    
    // Các phương thức chính:
    - addAccount(Account account)               // Thêm tài khoản
    - editAccount(String number, ...)           // Sửa thông tin
    - removeAccount(String number)              // Xóa tài khoản
    - searchAccountByNumber(String number)      // Tìm kiếm theo số
    - printAllAccounts()                        // In tất cả tài khoản
}
```

---

### 8️⃣ **BankManagementGUI.java** - Giao Diện Swing (Yêu Cầu 2)
Ứng dụng giao diện đồ họa chính để tương tác với hệ thống.


## 🔧 Các Chức Năng Chính

### 1. **Mở Tài Khoản Mới**
**Mục Đích:** Tạo khách hàng mới + tài khoản đầu tiên

**Quy Trình:**
1. Click nút "Mở Tài Khoản Mới"
2. Nhập thông tin khách hàng:
   - Họ tên
   - Email
   - Điện thoại
   - Username
   - Địa chỉ
   - Số thẻ
3. Nhập thông tin tài khoản:
   - Số tài khoản
   - Loại (Saving/Current)
4. Click OK

**Kết Quả:** Tạo khách hàng + tài khoản với số dư ban đầu = 0

**Ràng Buộc:**
- Tất cả trường bắt buộc phải nhập
- Số tài khoản phải duy nhất

---

### 2. **Tìm Kiếm Tài Khoản**
**Mục Đích:** Xem chi tiết thông tin một tài khoản

**Quy Trình:**
1. Click "Tìm Kiếm Tài Khoản"
2. Nhập số tài khoản
3. Click OK

**Kết Quả:** Hiển thị:
- Số tài khoản
- Số dư hiện tại
- Mô tả
- Chủ tài khoản (tên, email, điện thoại)
- Loại tài khoản
- Lãi suất (nếu là Saving Account)

**Lỗi:** Nếu không tìm thấy → "Không tìm thấy tài khoản"

---

### 3. **Nạp Tiền**
**Mục Đích:** Thêm tiền vào tài khoản

**Quy Trình:**
1. Click "Nạp Tiền"
2. Nhập số tài khoản
3. Nhập số tiền cần nạp (phải > 0)
4. Click OK

**Kết Quả:** 
- Số dư tăng lên
- Hiển thị số tiền nạp
- Hiển thị số dư mới

**Kiểm Tra:**
```
Nếu amount > 0:
    balance += amount
    ✓ Thành công
Nếu amount <= 0:
    ✗ Lỗi: "So tien nap phai lon hon 0"
```

---

### 4. **Rút Tiền**
**Mục Đích:** Rút tiền từ tài khoản

**Quy Trình:**
1. Click "Rút Tiền"
2. Nhập số tài khoản
3. Nhập số tiền cần rút
4. Click OK

**Kết Quả:** 
- Số dư giảm đi
- Hiển thị số tiền rút
- Hiển thị số dư mới

**Kiểm Tra (Saving Account):**
```
Nếu amount > 0 AND amount <= balance:
    balance -= amount
    ✓ Thành công
Nếu amount <= 0:
    ✗ Lỗi: "So tien rut phai lon hon 0"
Nếu amount > balance:
    ✗ Lỗi: "So du khong du de rut"
```

**Kiểm Tra (Current Account):**
```
Nếu amount > 0 AND amount <= (balance + overdraftLimit):
    balance -= amount
    ✓ Thành công (có thể rút vượt số dư)
Nếu amount > balance + overdraftLimit:
    ✗ Lỗi: "Vuot han muc thau chi"
```

---

### 5. **Kiểm Tra Số Dư**
**Mục Đích:** Xem số tiền hiện có trong tài khoản

**Quy Trình:**
1. Click "Kiểm Tra Số Dư"
2. Nhập số tài khoản
3. Click OK

**Kết Quả:** Hiển thị:
- Số tài khoản
- Số dư hiện tại
- Chủ tài khoản

---

### 6. **Xóa Tài Khoản**
**Mục Đích:** Xóa một tài khoản khỏi danh sách

**Quy Trình:**
1. Click "Xóa Tài Khoản"
2. Nhập số tài khoản
3. Xác nhận: "Bạn chắc chắn muốn xóa?"
4. Click Yes

**Kết Quả:** Tài khoản bị xóa khỏi hệ thống


## 📊 Luồng Dữ Liệu

### Lưu Trữ Dữ Liệu

```
CustomerController
    ↓
    └─→ List<Customer> customerList
        └─→ [Customer 1, Customer 2, Customer 3, ...]
            ├─→ Account 1
            ├─→ Account 2
            └─→ ...

AccountController
    ↓
    └─→ List<Account> accountList
        └─→ [Account 1, Account 2, Account 3, ...]
```


## 📂 Dữ Liệu Mẫu

### Khách Hàng

| ID | Họ Tên | Email | Điện Thoại | Username | Địa Chỉ | Số Thẻ |
|----|--------|-------|-----------|----------|---------|--------|
| 1 | Nguyễn Văn A | a@gmail.com | 0901111111 | vana | Hà Nội | 1234-5678 |
| 2 | Trần Thị B | b@gmail.com | 0902222222 | tranb | TP HCM | 1234-5679 |
| 3 | Lê Văn C | c@gmail.com | 0903333333 | levanc | Đà Nẵng | 1234-5680 |

### Tài Khoản

| Số TK | Loại | Chủ Tài Khoản | Số Dư | Lãi Suất/Hạn Mức | Trạng Thái |
|-------|------|--------------|-------|------------------|-----------|
| SV001 | Saving | Nguyễn Văn A | 5,000,000 | 5.0% | ACTIVE |
| CT001 | Current | Nguyễn Văn A | 2,000,000 | 5M (thấu chi) | ACTIVE |
| SV002 | Saving | Trần Thị B | 10,000,000 | 5.5% | ACTIVE |
| CT002 | Current | Lê Văn C | 3,500,000 | 5M (thấu chi) | ACTIVE |

**Ghi Chú:**
- Saving Account: Cho phép lãi suất, không cho rút quá số dư
- Current Account: Cho phép thấu chi (rút vượt số dư trong giới hạn)

---

## 🔍 Các Trường Dữ Liệu

### Customer (Khách Hàng)
- **id**: int (duy nhất, tự tăng)
- **name**: String (họ tên)
- **email**: String (email)
- **phoneNo**: String (số điện thoại)
- **username**: String (tên đăng nhập)
- **address**: String (địa chỉ)
- **cardNo**: String (số CCCD/CMND)

### Account (Tài Khoản)
- **number**: String (số tài khoản, duy nhất)
- **balance**: double (số dư)
- **description**: String (mô tả)
- **owner**: Customer (chủ tài khoản)

### SavingAccount (Tài Khoản Tiết Kiệm)
- Kế thừa từ Account +
- **accountTitle**: String (tên tài khoản)
- **status**: String (ACTIVE/INACTIVE/CLOSED)
- **interest**: double (lãi suất %)

### CurrentAccount (Tài Khoản Thanh Toán)
- Kế thừa từ Account +
- **accountTitle**: String (tên tài khoản)
- **status**: String (ACTIVE/INACTIVE/CLOSED)
- **overdraftLimit**: double (hạn mức thấu chi)

---

## ⚠️ Các Ràng Buộc & Quy Tắc

### Ràng Buộc Dữ Liệu
1. **ID Khách Hàng**: Phải duy nhất, không được trùng lặp
2. **Số Tài Khoản**: Phải duy nhất, không được trùng lặp
3. **Số Dư**: Không thể là số âm cho SavingAccount
4. **Số Tiền Giao Dịch**: Phải > 0

### Quy Tắc Nạp/Rút Tiền

**Nạp Tiền (Deposit):**
```
✓ Điều Kiện: amount > 0
✓ Kết Quả: balance += amount
```

**Rút Tiền - Saving Account:**
```
✓ Điều Kiện 1: amount > 0
✓ Điều Kiện 2: amount <= balance
✓ Kết Quả: balance -= amount
✗ Nếu amount > balance: Lỗi "Số dư không đủ"
```

**Rút Tiền - Current Account:**
```
✓ Điều Kiện 1: amount > 0
✓ Điều Kiện 2: amount <= (balance + overdraftLimit)
✓ Kết Quả: balance -= amount (có thể âm)
✗ Nếu amount > balance + overdraftLimit: Lỗi "Vượt hạn mức"
```


## ✅ Kết Luận

Hệ thống **Bank Management System** cung cấp một nền tảng hoàn chỉnh để quản lý:
- ✓ Khách hàng ngân hàng
- ✓ Tài khoản (Tiết Kiệm & Thanh Toán)
- ✓ Giao dịch (Nạp/Rút tiền)
- ✓ Kiểm tra thông tin

Giao diện Swing thân thiện giúp người dùng dễ dàng tương tác mà không cần hiểu biết về lập trình.