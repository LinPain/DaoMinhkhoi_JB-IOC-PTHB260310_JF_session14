package bai2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StringToIntegerConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Danh sách lưu trữ các số nguyên chuyển đổi thành công
        List<Integer> validNumbers = new ArrayList<>();
        // Biến đếm số lượng chuỗi không hợp lệ
        int invalidCount = 0;

        System.out.println("=== CHƯƠNG TRÌNH CHUYỂN ĐỔI CHUỖI SANG SỐ NGUYÊN ===");
        System.out.println("Nhập các chuỗi từ bàn phím (Nhập 'exit' để dừng và xem kết quả):");

        while (true) {
            System.out.print("Nhập một chuỗi: ");
            String input = scanner.nextLine().trim(); // Đọc và loại bỏ khoảng trắng thừa

            // Kiểm tra ký hiệu kết thúc chương trình
            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            // Bỏ qua nếu người dùng chỉ nhấn Enter mà không nhập gì
            if (input.isEmpty()) {
                System.out.println("-> Chuỗi rỗng, vui lòng nhập lại.");
                continue;
            }

            // Xử lý chuyển đổi và bắt ngoại lệ
            try {
                // Thử chuyển đổi chuỗi sang số nguyên
                int number = Integer.parseInt(input);

                // Nếu không có lỗi, thêm vào danh sách hợp lệ
                validNumbers.add(number);
                System.out.println("-> Chuyển đổi thành công: " + number);

            } catch (NumberFormatException e) {
                // Bắt ngoại lệ nếu chuỗi chứa chữ, ký tự đặc biệt hoặc số thực
                invalidCount++;
                System.out.println("-> Lỗi: '" + input + "' không phải là số nguyên hợp lệ!");
            }
        }

        // Đóng scanner sau khi hoàn thành nhập liệu
        scanner.close();

        // Thống kê và hiển thị kết quả
        System.out.println("\n================ KẾT QUẢ THỐNG KÊ ================");
        System.out.println("• Số lượng chuỗi hợp lệ: " + validNumbers.size());
        System.out.println("• Số lượng chuỗi không hợp lệ: " + invalidCount);
        System.out.println("• Danh sách các số nguyên chuyển đổi thành công: " + validNumbers);
        System.out.println("==================================================");
    }
}