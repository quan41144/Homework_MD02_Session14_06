package hwss1406;

public class CartItem {
    private Product product;
    private int quantity;
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
    public double CalTotalPrice() {
        return product.getPrice() * quantity;
    }

    public static class FindNotFoundInCartException extends RuntimeException {
        public FindNotFoundInCartException() {
            super(CartItem.getMessage1());
        }
    }
    public static String getMessage1() {
        return "Không tìm thấy sản phẩm trong giỏ hàng";
    }
    public static class FindNotFoundProductException extends RuntimeException {
        public FindNotFoundProductException() {
            super(CartItem.getMessage2());
        }
    }
    public static String getMessage2() {
        return "Không tìm thấy sản phẩm trong menu sản phẩm";
    }
}
