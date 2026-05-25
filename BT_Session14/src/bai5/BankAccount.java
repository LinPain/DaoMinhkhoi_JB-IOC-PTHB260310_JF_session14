package bai5;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    // 1. Thuộc tính
    private String accountId;
    private double balance;

    // 2. Constructors
    public BankAccount() {
    }

    public BankAccount(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    // 3. Getter và Setter
    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // 4. Các chức năng nghiệp vụ

    // Gửi tiền (Deposit)
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Lỗi: Số tiền gửi phải lớn hơn 0.");
        }
        this.balance += amount;
        System.out.println("-> Gửi tiền thành công! Nạp " + String.format("%,.0f", amount) + "đ vào TK " + accountId);
    }

    // Rút tiền (Withdraw)
    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Lỗi: Số tiền rút phải lớn hơn 0.");
        }
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Lỗi: Số tiền rút (" + String.format("%,.0f", amount) + "đ) vượt quá số dư hiện có.");
        }
        this.balance -= amount;
        System.out.println("-> Rút tiền thành công! Đã rút " + String.format("%,.0f", amount) + "đ từ TK " + accountId);
    }

    // Chuyển tiền (Transfer)
    public void transfer(String targetAccountId, double amount, List<BankAccount> accountList)
            throws InvalidAmountException, InsufficientBalanceException, AccountNotFoundException {

        if (amount <= 0) {
            throw new InvalidAmountException("Lỗi: Số tiền chuyển phải lớn hơn 0.");
        }
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Lỗi: Tài khoản nguồn không đủ số dư để chuyển " + String.format("%,.0f", amount) + "đ.");
        }

        // Kiểm tra xem tài khoản đích có tồn tại trong danh sách hệ thống không
        BankAccount targetAccount = null;
        for (BankAccount acc : accountList) {
            if (acc.getAccountId().equals(targetAccountId)) {
                targetAccount = acc;
                break;
            }
        }

        if (targetAccount == null) {
            throw new AccountNotFoundException("Lỗi: Không tìm thấy tài khoản đích mang mã số '" + targetAccountId + "' trong hệ thống.");
        }

        // Nếu tất cả điều kiện đều hợp lệ, tiến hành thực hiện giao dịch
        this.withdraw(amount);       // Trừ tiền tài khoản nguồn (gọi lại hàm withdraw để tái sử dụng logic)
        targetAccount.deposit(amount); // Cộng tiền tài khoản đích (gọi lại hàm deposit)
        System.out.println("=> GIAO DỊCH CHUYỂN TIỀN THÀNH CÔNG!");
    }

    // Hàm bổ trợ hiển thị thông tin tài khoản gọn gàng
    @Override
    public String toString() {
        return "Tài khoản [Mã số: " + accountId + " | Số dư: " + String.format("%,.0f", balance) + "đ]";
    }

    // ==========================================================
    // 5. Xử lý trong hàm main() để kiểm thử hoạt động
    // ==========================================================
    public static void main(String[] args) {
        // Khởi tạo danh sách các tài khoản ngân hàng mẫu
        List<BankAccount> bankSystem = new ArrayList<>();
        BankAccount acc1 = new BankAccount("TK001", 500000);  // 500k
        BankAccount acc2 = new BankAccount("TK002", 1000000); // 1 triệu
        bankSystem.add(acc1);
        bankSystem.add(acc2);

        System.out.println("=== TRẠNG THÁI BAN ĐẦU CỦA HỆ THỐNG ===");
        for (BankAccount acc : bankSystem) {
            System.out.println(acc);
        }
        System.out.println("--------------------------------------------------\n");


        // --- THỬ NGHIỆM 1: CHỨC NĂNG GỬI TIỀN (DEPOSIT) ---
        System.out.println("[KỊCH BẢN 1] Thử nghiệm chức năng Gửi Tiền:");
        try {
            // Trường hợp hợp lệ
            acc1.deposit(200000);
            // Trường hợp lỗi (Số tiền âm) -> Sẽ nhảy vào khối catch
            acc1.deposit(-50000);
        } catch (InvalidAmountException e) {
            System.out.println("[Bắt Ngoại Lệ] " + e.getMessage());
        }
        System.out.println("Trạng thái sau KB1: " + acc1 + "\n");


        // --- THỬ NGHIỆM 2: CHỨC NĂNG RÚT TIỀN (WITHDRAW) ---
        System.out.println("[KỊCH BẢN 2] Thử nghiệm chức năng Rút Tiền:");
        try {
            // Trường hợp hợp lệ
            acc2.withdraw(300000);
            // Trường hợp lỗi (Vượt quá số dư hiện tại của acc2 là 700k)
            acc2.withdraw(900000);
        } catch (Exception e) { // Dùng Exception để bắt chung cả 2 loại lỗi của hàm withdraw
            System.out.println("[Bắt Ngoại Lệ] " + e.getMessage());
        }
        System.out.println("Trạng thái sau KB2: " + acc2 + "\n");


        // --- THỬ NGHIỆM 3: CHỨC NĂNG CHUYỂN TIỀN (TRANSFER) ---
        System.out.println("[KỊCH BẢN 3] Thử nghiệm chức năng Chuyển Tiền:");

        // Tình huống 3.1: Chuyển tiền sang tài khoản KHÔNG tồn tại
        System.out.println("• Tình huống 3.1: Chuyển tiền tới tài khoản lạ");
        try {
            acc1.transfer("TK999", 100000, bankSystem);
        } catch (Exception e) {
            System.out.println("[Bắt Ngoại Lệ] " + e.getMessage());
        }

        // Tình huống 3.2: Chuyển tiền hợp lệ từ TK002 sang TK001
        System.out.println("\n• Tình huống 3.2: Thực hiện chuyển tiền hợp lệ (Chuyển 400.000đ từ TK002 sang TK001)");
        try {
            acc2.transfer("TK001", 400000, bankSystem);
        } catch (Exception e) {
            System.out.println("[Bắt Ngoại Lệ] " + e.getMessage());
        }

        // --- TỔNG KẾT ---
        System.out.println("\n==================================================");
        System.out.println("=== TRẠNG THÁI CUỐI CÙNG CỦA HỆ THỐNG ===");
        for (BankAccount acc : bankSystem) {
            System.out.println(acc);
        }
        System.out.println("==================================================");
    }
    // Lỗi khi số tiền nhập vào <= 0
    class InvalidAmountException extends Exception {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    // Lỗi khi tài khoản không đủ số dư để thực hiện giao dịch
    class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super(message);
        }
    }

    // Lỗi khi không tìm thấy tài khoản đích trong hệ thống
    class AccountNotFoundException extends Exception {
        public AccountNotFoundException(String message) {
            super(message);
        }
    }
}
