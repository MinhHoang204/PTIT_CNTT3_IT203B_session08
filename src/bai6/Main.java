package bai6;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Chọn kênh bán hàng:");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS");

        int choice = Integer.parseInt(sc.nextLine());
        SalesChannelFactory factory = null;
        switch (choice) {
            case 1:
                factory = new WebsiteFactory();
                break;
            case 2:
                factory = new MobileAppFactory();
                break;
            case 3:
                factory = new POSFactory();
                break;
            default:
                System.out.println("Không hợp lệ!");
                return;
        }

        OrderService orderService = new OrderService(factory);
        System.out.print("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());
        orderService.processOrder(price, quantity);
    }
}