package bai3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankWithdrawalSimulation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khởi tạo thông tin tài khoản ngân hàng
        long balance = 1000000;          // Số dư ban đầu: 1.000.000đ
        final long MIN_BALANCE = 50000;   // Số dư tối thiểu: 50.000đ

        System.out.println("=== HỆ THỐNG MÁY ATM TỰ ĐỘNG ===");
        System.out.println("Số dư hiện tại của bạn: " + String.format("%,d", balance) + " VNĐ");

        long withdrawAmount = 0;
        boolean isValidInput = false;

        // 1. Nhập số tiền và xử lý ngoại lệ định dạng (Nhập chữ, ký tự đặc biệt)
        try {
            System.out.print("Nhập số tiền bạn muốn rút: ");
            withdrawAmount = scanner.nextLong();
            isValidInput = true; // Đánh dấu dữ liệu nhập là số hợp lệ

        } catch (InputMismatchException e) {
            // Xử lý lỗi khi người dùng nhập chữ, ký tự đặc biệt hoặc số thực
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
        } finally {
            scanner.close(); // Đảm bảo giải phóng tài nguyên Scanner
        }

        // 2. Kiểm tra các điều kiện nghiệp vụ ngân hàng nếu đầu vào là số hợp lệ
        if (isValidInput) {
            // Kiểm tra trường hợp nhập số tiền âm hoặc bằng 0 (bảo vệ logic hệ thống)
            if (withdrawAmount <= 0) {
                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0đ!");
            }
            // Trường hợp 1: Số tiền rút lớn hơn số dư hiện có
            else if (withdrawAmount > balance) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            }
            // Trường hợp 2: Số dư còn lại sau khi rút nhỏ hơn số dư tối thiểu (50.000đ)
            else if ((balance - withdrawAmount) < MIN_BALANCE) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }
            // Trường hợp 3: Thỏa mãn tất cả điều kiện -> Rút tiền thành công
            else {
                balance -= withdrawAmount; // Trừ tiền trong tài khoản

                System.out.println("\n GIAO DỊCH THÀNH CÔNG!");
                System.out.println("• Số tiền đã rút: " + String.format("%,d", withdrawAmount) + " VNĐ");
                System.out.println("• Số dư còn lại trong tài khoản: " + String.format("%,d", balance) + " VNĐ");
            }
        }
    }
}
