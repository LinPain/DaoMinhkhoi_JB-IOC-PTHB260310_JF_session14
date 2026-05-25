package bai6;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        // Khởi tạo danh sách sản phẩm có sẵn trong cửa hàng (Store Products)
        List<Product> storeProducts = new ArrayList<>();
        storeProducts.add(new Product("P001", "iPhone 15", 22000000));
        storeProducts.add(new Product("P002", "MacBook Air", 26000000));
        storeProducts.add(new Product("P003", "iPad Pro", 18000000));
        storeProducts.add(new Product("P004", "AirPods Pro", 5500000));

        int choice = -1;

        while (choice != 0) {
            System.out.println("\n================ CỬA HÀNG ĐIỆN TỬ ================");
            System.out.println("1. Xem danh sách sản phẩm có sẵn");
            System.out.println("2. Thêm sản phẩm vào giỏ hàng");
            System.out.println("3. Xóa sản phẩm khỏi giỏ hàng");
            System.out.println("4. Xem giỏ hàng hiện tại");
            System.out.println("5. Hiển thị tổng tiền & Thanh toán");
            System.out.println("0. Thoát chương trình");
            System.out.print("Mời bạn chọn chức năng (0-5): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Đọc bỏ dòng trống sau khi nhập số
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập vào một số nguyên từ 0 đến 5!");
                scanner.nextLine(); // Xóa bộ nhớ đệm lỗi
                continue;
            }

            switch (choice) {
                case 1: // Xem danh sách sản phẩm
                    System.out.println("\n--- DANH SÁCH SẢN PHẨM CÓ SẴN ---");
                    for (Product p : storeProducts) {
                        System.out.println(p);
                    }
                    break;

                case 2: // Thêm vào giỏ hàng
                    System.out.print("Nhập mã sản phẩm muốn mua: ");
                    String addId = scanner.nextLine().trim();

                    // Tìm kiếm sản phẩm trong kho
                    Product selectedProduct = null;
                    for (Product p : storeProducts) {
                        if (p.getId().equalsIgnoreCase(addId)) {
                            selectedProduct = p;
                            break;
                        }
                    }

                    if (selectedProduct == null) {
                        System.out.println("Lỗi: Mã sản phẩm không tồn tại trong cửa hàng!");
                        break;
                    }

                    // Nhập số lượng và bắt ngoại lệ sai định dạng/số âm
                    int quantity = 0;
                    try {
                        System.out.print("Nhập số lượng mua: ");
                        quantity = scanner.nextInt();
                        scanner.nextLine();

                        if (quantity <= 0) {
                            System.out.println("Lỗi: Số lượng không hợp lệ!");
                            break;
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Số lượng không hợp lệ!");
                        scanner.nextLine(); // Xóa bộ nhớ đệm
                        break;
                    }

                    // Thực hiện thêm vào giỏ
                    cart.addToCart(selectedProduct, quantity);
                    break;

                case 3: // Xóa sản phẩm khỏi giỏ hàng
                    System.out.print("Nhập mã sản phẩm muốn xóa khỏi giỏ: ");
                    String removeId = scanner.nextLine().trim();
                    try {
                        cart.removeFromCart(removeId);
                    } catch (ProductNotFoundException e) {
                        // Bắt và in thông báo lỗi không tìm thấy sản phẩm trong giỏ
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4: // Xem giỏ hàng
                    System.out.println();
                    cart.displayCart();
                    break;

                case 5: // Tổng tiền và thanh toán
                    System.out.println();
                    cart.displayCart();
                    double totalMoney = cart.checkout();
                    System.out.println("----------------------------------------");
                    System.out.println("TỔNG TIỀN CẦN THANH TOÁN: " + String.format("%,.0f", totalMoney) + " VNĐ");
                    break;

                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng dịch vụ của cửa hàng!");
                    break;

                default:
                    System.out.println("Lỗi: Chức năng không hợp lệ, vui lòng chọn từ 0 đến 5.");
            }
        }
        scanner.close();
    }
}
