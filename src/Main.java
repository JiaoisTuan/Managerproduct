import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== CHƯƠNG TRÌNH QUẢN LÝ SẢN PHẨM =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Tìm kiếm sản phẩm theo tên");
            System.out.println("4. Sửa thông tin sản phẩm");
            System.out.println("5. Xóa sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá (Tăng dần)");
            System.out.println("0. Thoát chương trình");
            System.out.print("➤ Mời bạn chọn chức năng (0-6): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- THÊM SẢN PHẨM ---");
                    System.out.print("Nhập ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nhập tên sản phẩm: ");
                    String name = scanner.nextLine();

                    System.out.print("Nhập giá sản phẩm: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();

                    manager.addProduct(id, name, price);
                    break;

                case 2:
                    System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
                    manager.display();
                    break;

                case 3:
                    System.out.println("\n--- TÌM KIẾM SẢN PHẨM ---");
                    System.out.print("Nhập tên sản phẩm cần tìm: ");
                    String searchName = scanner.nextLine();
                    manager.searchProduct(searchName);
                    break;

                case 4:
                    System.out.println("\n--- SỬA THÔNG TIN SẢN PHẨM ---");
                    System.out.print("Nhập ID của sản phẩm cần sửa: ");
                    int idEdit = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập ID mới: ");
                    int newId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nhập Tên mới: ");
                    String newName = scanner.nextLine();

                    System.out.print("Nhập Giá mới: ");
                    double newPrice = scanner.nextDouble();
                    scanner.nextLine();

                    manager.editProduct(idEdit, newId, newName, newPrice);
                    break;

                case 5:
                    System.out.println("\n--- XÓA SẢN PHẨM ---");
                    System.out.print("Nhập ID sản phẩm cần xóa: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    manager.deleteProduct(deleteId);
                    break;

                case 6:
                    System.out.println("\n--- SẮP XẾP SẢN PHẨM ---");
                    manager.sortAscending();
                    System.out.println("Đã sắp xếp danh sách theo giá tăng dần!");
                    manager.display();
                    break;

                case 0:
                    System.out.println("\nCảm ơn bạn đã sử dụng phần mềm. Tạm biệt!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("\n⚠ Lựa chọn không hợp lệ. Vui lòng nhập số từ 0 đến 6!");
            }
        }

        scanner.close();
    }
}