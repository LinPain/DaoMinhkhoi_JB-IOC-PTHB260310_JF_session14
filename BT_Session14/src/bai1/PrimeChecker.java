package bai1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PrimeChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean isValidInput = false;

        // 1. Nhập dữ liệu và xử lý ngoại lệ
        try {
            System.out.print("Nhập vào một số nguyên dương: ");
            number = scanner.nextInt();
            isValidInput = true; // Đánh dấu đã nhập đúng định dạng số nguyên

        } catch (InputMismatchException e) {
            // Xử lý trường hợp nhập chữ, ký tự đặc biệt hoặc số thực
            System.out.println("Lỗi: Dữ liệu nhập vào không phải là số nguyên!");
        } finally {
            scanner.close(); // Đảm bảo đóng Scanner để tránh rò rỉ tài nguyên
        }

        // 2. Nếu định dạng đầu vào đúng, tiến hành kiểm tra giá trị và logic số nguyên tố
        if (isValidInput) {
            if (number <= 0) {
                // Xử lý trường hợp nhập số âm hoặc số 0
                System.out.println("Lỗi: Số nhập vào phải lớn hơn 0 mới có thể kiểm tra số nguyên tố.");
            } else {
                // Tiến hành kiểm tra số nguyên tố
                if (isPrime(number)) {
                    System.out.println(number + " là số nguyên tố.");
                } else {
                    System.out.println(number + " không phải là số nguyên tố.");
                }
            }
        }
    }

    /**
     * Hàm kiểm tra một số có phải là số nguyên tố hay không.
     * Số nguyên tố là số lớn hơn 1 và chỉ chia hết cho 1 và chính nó.
     */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false; // Số 1 không phải là số nguyên tố
        }
        // Kiểm tra từ 2 đến căn bậc hai của n để tối ưu hiệu năng
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; // Chia hết cho số khác ngoài 1 và chính nó
            }
        }
        return true;
    }
}
