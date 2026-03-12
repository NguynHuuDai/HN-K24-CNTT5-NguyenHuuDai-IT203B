import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ProductManagement{
    ArrayList<Product> products = new ArrayList<>();
    Scanner sc = new Scanner(System.in);


    public void addProduct(){
        System.out.println("Nhập id sản phẩm: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập tên sản phẩm: ");
        String name = sc.nextLine();
        System.out.println("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập số lượng sản phẩm: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập danh mục sản phẩm: ");
        String category = sc.nextLine();
        if (products.size() > 0) {
            try {
                InvalidProductException.checkDuplicateId(new Product(id, name, price, quantity, category), products.toArray(new Product[0]));
                products.add(new Product(id, name, price, quantity, category));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            products.add(new Product(id, name, price, quantity, category));
        }
    }
    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
        } else {
            System.out.println("Danh sách sản phẩm:");
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }
    public void updateProductQuantity() {
        System.out.println("Nhập id sản phẩm cần cập nhật số lượng: ");
        int id = Integer.getInteger(sc.nextLine());
        System.out.println("Nhập số lượng mới: ");
        int newQuantity = Integer.getInteger(sc.nextLine());
        for (Product product : products) {
            if (product.getId() == id) {
                product.setQuantity(newQuantity);
                System.out.println("Cập nhật số lượng thành công cho sản phẩm có id: " + id);
                return;
            }
        }
    }
    public void deleteOutOfStockProducts() {
        products.removeIf(product -> product.getQuantity() == 0);
        System.out.println("Đã xóa các sản phẩm đã hết hàng.");
    }
}
