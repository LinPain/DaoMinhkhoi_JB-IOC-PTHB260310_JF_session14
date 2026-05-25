package bai4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneNumberManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Danh sách lưu các số điện thoại hợp lệ
        List<String> validPhones = new ArrayList<>();
        // Danh sách lưu các số điện thoại KHÔNG hợp lệ kèm lý do lỗi
        List<String> invalidPhonesWithReason = new ArrayList<>();

        System.out.println("=== HỆ THỐNG KIỂM TRA SỐ ĐIỆN THOẠI ===");
        System.out.println("Nhập chuỗi các số điện thoại (ngăn cách nhau bởi dấu phẩy):");
        System.out.print("Đầu vào: ");
        String input = scanner.nextLine();

        // Tách chuỗi đầu vào dựa trên dấu phẩy (,)
        String[] rawPhoneArray = input.split(",");

        // Duyệt qua từng số điện thoại để xử lý và kiểm tra
        for (String rawPhone : rawPhoneArray) {
            // Loại bỏ khoảng trắng dư thừa ở đầu và cuối chuỗi (nếu có) khi người dùng nhập ", "
            String phone = rawPhone.trim();

            // Bỏ qua trường hợp chuỗi rỗng do nhập liên tiếp nhiều dấu phẩy (ví dụ: 0123456789,,0987654321)
            if (phone.isEmpty()) {
                continue;
            }

            try {
                // Sử dụng try-catch kết hợp phương thức tự định nghĩa để kiểm tra tính hợp lệ
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);

                // Nếu không có ngoại lệ nào bị ném ra -> Số điện thoại hợp lệ
                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {
                // Nếu bắt được ngoại lệ -> Số điện thoại không hợp lệ, lưu lại kèm lý do lỗi
                String errorLog = "Giá trị: [" + phone + "] - Lý do: " + e.getMessage();
                invalidPhonesWithReason.add(errorLog);
            }
        }

        // Đóng scanner sau khi hoàn thành
        scanner.close();

        // 3. Hiển thị kết quả ra màn hình
        printResults(validPhones, invalidPhonesWithReason);
    }

    /**
     * Hàm phụ trợ dùng để hiển thị kết quả thống kê một cách rõ ràng.
     */
    private static void printResults(List<String> validList, List<String> invalidList) {
        System.out.println("\n================ KẾT QUẢ XỬ LÝ ================");

        // 1. In danh sách hợp lệ
        System.out.println("✓ DANH SÁCH SỐ ĐIỆN THOẠI HỢP LỆ (" + validList.size() + "):");
        if (validList.isEmpty()) {
            System.out.println("  (Không có số điện thoại nào hợp lệ)");
        } else {
            for (String phone : validList) {
                System.out.println("  + " + phone);
            }
        }

        System.out.println();

        // 2. In danh sách không hợp lệ kèm lý do
        System.out.println("✗ DANH SÁCH SỐ ĐIỆN THOẠI KHÔNG HỢP LỆ (" + invalidList.size() + "):");
        if (invalidList.isEmpty()) {
            System.out.println("  (Không có số điện thoại lỗi)");
        } else {
            for (String errorLog : invalidList) {
                System.out.println("  - " + errorLog);
            }
        }
        System.out.println("===============================================");
    }
}
