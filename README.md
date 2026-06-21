# Bank Management System (Mini-Project 1)

Bài tập OOP với Java - Hệ thống quản lý ngân hàng đơn giản 
## Cấu trúc project

```
bank-management/
└── src/
    ├── model/
    │   ├── Account.java          (abstract, lớp cha)
    │   ├── SavingAccount.java    (kế thừa Account)
    │   ├── CurrentAccount.java   (kế thừa Account)
    │   ├── Customer.java
    │   └── Bank.java
    ├── controller/
    │   ├── CustomerController.java
    │   └── AccountController.java
    └── app/
        └── Main.java   (lớp Demo - chứa menu console)
```

# Chạy chương trình
run BankManagementGUI.java
```


## Các chức năng đã cài đặt (đúng yêu cầu đề bài)

1. Các lớp có đầy đủ field private + getter/setter.
2. `AccountController`, `CustomerController` dùng `ArrayList` để lưu danh sách, có add/edit/remove/search.
3. `SavingAccount`, `CurrentAccount` kế thừa từ `Account` (abstract class), override `viewAccount()`.
4. Lớp `Main` (Demo) có menu console với các chức năng:
   - Mở tài khoản cho khách hàng, thêm vào danh sách
   - Tìm kiếm tài khoản từ danh sách
   - Nạp tiền vào tài khoản
   - Rút tiền từ tài khoản
   - Kiểm tra (hiển thị) số dư tài khoản
   - (Thêm) Hiển thị danh sách khách hàng / tài khoản, xóa tài khoản

## Ghi chú

- Khi khởi động, chương trình đã tạo sẵn 1 khách hàng mẫu (id=1, "Nguyen Van A") và 1 tài khoản tiết kiệm mẫu (số "SV001") để bạn test menu ngay không cần nhập liệu từ đầu.
- `CurrentAccount` override `withdraw()` để cho phép rút vượt số dư trong giới hạn `overdraftLimit` (thể hiện tính đa hình - polymorphism).
