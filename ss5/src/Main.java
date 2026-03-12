import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        int choice = 0;
        do{
            ProductManagement pr = new ProductManagement();
            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhập số lượng theo id");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("Vui lòng nhập lựa chọn của bạn: ");

            choice = Integer.parseInt(pr.sc.nextLine());
            switch (choice){
                case 1:
                    pr.addProduct();
                    break;
                case 2:
                    pr.displayProducts();
                    break;
                case 3:
                    pr.updateProductQuantity();
                    break;
                case 4:
                    pr.deleteOutOfStockProducts();
                    break;
                case 0:
                    System.out.println("Thoát chương trình");
                    break;
            }

        }while (choice != 0);

    }
}
