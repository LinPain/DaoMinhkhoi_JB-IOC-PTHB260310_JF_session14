package bai6;

class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Phương thức tính thành tiền cho từng danh mục sản phẩm
    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%s | Số lượng: %-3d | Thành tiền: %,.0f VNĐ",
                product.toString(), quantity, getTotalPrice());
    }
}
