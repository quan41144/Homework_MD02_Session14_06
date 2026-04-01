package hwss1406;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
    DecimalFormat df = new DecimalFormat("#,###" + " VND");
    List<CartItem> list = new ArrayList<CartItem>();
    public void addtoCart(Product product, int quantity) {
        boolean isExist = false;
        for (CartItem item : list) {
            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                isExist = true;
                System.out.println("Đã thêm " + quantity + " " + product.getName() + " vào giỏ hàng");
                break;
            }
        }
        if (!isExist) {
            CartItem newCartItem = new CartItem(product, quantity);
            list.add(newCartItem);
        }
    }
    public void removeFromCart(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Số lượng phải lớn hơn 0!");
            return;
        }
        Iterator<CartItem> ite = list.iterator();
        while (ite.hasNext()) {
            CartItem item = ite.next();
            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {
                int newQuantity = item.getQuantity() - quantity;
                if (newQuantity <= 0) {
                    ite.remove();
                    System.out.println("Đã xóa sản phẩm " + item.getProduct().getName() + " trong giỏ hàng");
                }
                else {
                    item.setQuantity(newQuantity);
                    System.out.println("Đã xóa " + quantity + " sản phẩm " + product.getName() + " trong giỏ hàng | Còn lại: " + newQuantity);
                }
                return;
            }
        }
        System.out.println(new CartItem.FindNotFoundInCartException().getMessage());
    }
    public void displayCart() {
        System.out.println("============== DANH SÁCH SẢN PHẨM TRONG GIỎ HÀNG ==============");
        for (CartItem item : list) {
            System.out.println(" - ID: " + item.getProduct().getId() + " | NAME: " + item.getProduct().getName() + " | PRICE: " + df.format(item.getProduct().getPrice()) + " | QUANTITY: " + item.getQuantity());
        }
        System.out.println("===============================================================");
    }
    public void checkout() {
        double sum = 0;
        if (list.isEmpty()) {
            System.out.println("Giỏ hàng đang trống!");
            return;
        }
        System.out.println("Đang thanh toán...");
        for (CartItem item : list) {
            sum += item.CalTotalPrice();
        }
        list.clear();
        System.out.println("Tổng số tiền thanh toán " + df.format(sum));
        System.out.println("======== XIN CẢM ƠN ========");
    }
}
