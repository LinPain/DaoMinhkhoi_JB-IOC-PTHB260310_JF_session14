package bai4;

// Lớp ngoại lệ tự định nghĩa kế thừa từ Exception
public class InvalidPhoneNumberLengthException extends Exception {

    // Constructor không tham số
    public InvalidPhoneNumberLengthException() {
        super();
    }

    // Constructor nhận thông điệp báo lỗi
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    /**
     * Phương thức kiểm tra tính hợp lệ của số điện thoại.
     * Nếu không hợp lệ, ném ra ngoại lệ InvalidPhoneNumberLengthException.
     */
    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        // 1. Kiểm tra độ dài (phải đúng 10 ký tự)
        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai độ dài (Độ dài thực tế: " + phone.length() + " ký tự, yêu cầu: 10)");
        }

        // 2. Kiểm tra ký tự không hợp lệ (Chữ cái, ký tự đặc biệt, khoảng trắng)
        // Duyệt qua từng ký tự trong chuỗi số điện thoại
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (!Character.isDigit(c)) {
                throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ (Phát hiện ký tự: '" + c + "')");
            }
        }
    }
}
