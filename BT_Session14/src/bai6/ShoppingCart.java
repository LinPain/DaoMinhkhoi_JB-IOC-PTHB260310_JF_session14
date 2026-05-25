package bai6;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public List<CartItem> getItems() {
        return items;
    }

    // Thêm sản phẩm vào giỏ hàng
    public void addToCart(Product product, int quantity) {
        // Kiểm tra xem sản phẩm đã có trong giỏ hàng chưa
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                System.out.println("-> Đã cập nhật số lượng cho sản phẩm: " + product.getName());
                return;
            }
        }
        // Nếu chưa có, thêm mới một mục vào giỏ
        items.add(new CartItem(product, quantity));
        System.out.println("-> Đã thêm mới sản phẩm vào giỏ hàng: " + product.getName());
    }

    // Xóa sản phẩm khỏi giỏ hàng theo mã (Ném ngoại lệ nếu không tìm thấy)
    public void removeFromCart(String productId) throws ProductNotFoundException {
        CartItem itemToRemove = null;
        for (CartItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(productId)) {
                itemToRemove = item;
                break;
            }
        }

        if (itemToRemove == null) {
            throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm trong giỏ hàng!");
        }

        items.remove(itemToRemove);
        System.out.println("-> Đã xóa thành công sản phẩm khỏi giỏ hàng!");
    }

    // Hiển thị toàn bộ giỏ hàng
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Giỏ hàng của bạn đang trống.");
            return;
        }
        System.out.println("--- CHI TIẾT GIỎ HÀNG ---");
        for (CartItem item : items) {
            System.out.println(item);
        }
    }

    // Tính tổng tiền cần thanh toán
    public double checkout() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
}
