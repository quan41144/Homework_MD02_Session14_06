package hwss1406;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###" + " VND");
        List<Product> products = new ArrayList<>();
        products.add(new Product("P01","iPhone 17 Pro Max (256GB)", 34990000));
        products.add(new Product("P02","Samsung Galaxy A26 5G (256GB)", 7990000));
        products.add(new Product("P03","Laptop ASUS Zenbook AI Series", 28000000));
        products.add(new Product("P04","Robot hút bụi Ecovacs Deebot (Gen 2026)", 12500000));
        products.add(new Product("P05","Nồi chiên không dầu Philips (Dòng cao cấp)", 4200000));
        products.add(new Product("P06","Máy lọc không khí Xiaomi Smart Air Purifier", 3500000));
        products.add(new Product("P07","Sạc dự phòng AVA+ 12W DS808A", 380000));
        products.add(new Product("P08","Quần ống loe nữ công sở (Flared Trousers)", 570000));
        products.add(new Product("P09","Áo sơ mi lụa thắt nơ cổ (Doris Top)", 550000));
        products.add(new Product("P10","Tai nghe Bluetooth Marshall Major V", 3900000));

        while(true){
            System.out.println("=========== MENU ===========");
            System.out.println("1. Xem danh sách sản phẩm");
            System.out.println("2. Thêm sản phẩm vào giỏ hàng");
            System.out.println("3. Xóa sản phẩm khỏi giỏ hàng");
            System.out.println("4. Xem giỏ hàng");
            System.out.println("5. Thanh toán");
            System.out.println("0. Thoát");
            System.out.println("===========================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch(choice){
                case 1:
                    System.out.println("============= DANH SÁCH SẢN PHẨM ==============");
                    for (Product p : products) {
                        System.out.println(" - " + p.getId() + " | " + p.getName() + " | " + df.format(p.getPrice()));
                    }
                    System.out.println("===============================================");
                    break;
                case 2:
                    System.out.print("Nhập id sản phẩm cần thêm: ");
                    String id = sc.nextLine();
                    boolean found = false;
                    for (Product p : products){
                        if (p.getId().equalsIgnoreCase(id)){
                            System.out.print("Nhập số lượng sản phẩm cần thêm: ");
                            int quantity = Integer.parseInt(sc.nextLine());
                            cart.addtoCart(p, quantity);
                            found = true;
                            break;
                        }
                    }
                    if (!found){
                        System.out.println(new CartItem.FindNotFoundProductException().getMessage());
                    }
                    break;
                case 3:
                    System.out.print("Nhập id sản phẩm cần xóa: ");
                    String id3 = sc.nextLine();
                    boolean isRemove = false;
                    for (int i = 0; i < cart.list.size(); i++) {
                        CartItem c = cart.list.get(i);
                        if (c.getProduct().getId().equalsIgnoreCase(id3)){
                            System.out.print("Nhập số lượng sản phẩm cần xóa: ");
                            int quantity = Integer.parseInt(sc.nextLine());
                            cart.removeFromCart(c.getProduct(), quantity);
                            isRemove = true;
                            break;
                        }
                    }
                    if (!isRemove){
                        System.out.println(new CartItem.FindNotFoundInCartException().getMessage());
                    }
                    break;
                case 4:
                    cart.displayCart();
                    break;
                case 5:
                    cart.checkout();
                    break;
                case 0:
                    System.out.println("Xin cảm ơn");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
