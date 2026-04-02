import java.util.*;

public class ProductManager {
    private List<Product> productList;

    public ProductManager() {
        this.productList = new ArrayList<>();
    }

    public void addProduct(int id, String name, double price) {
        Product product = new Product(id, name, price);
        this.productList.add(product);
        System.out.println("Sản phẩm đã được thêm ");

    }

    public void display() {
        for (Product out : productList) {
            System.out.println(out);
        }
    }

    public void searchProduct(String name) {
        boolean isFound = false;
        for (Product out : productList) {
            if (out.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("Đã tìm thấy sản phầm" + out);
                isFound = true;

            }
        }
        if (!isFound) {
            System.out.println("Không tìm thấy sản phẩm này ");
        }

    }


    public void editProduct(int idEdit, int newID, String newName, double newPrice) {
        boolean isFound = false;
        for (Product product : productList) {
            if (product.getId() == idEdit) {
                product.setId(newID);
                product.setName(newName);
                product.setPrice(newPrice);
                isFound = true;


            }
            if (isFound) {
                System.out.println("Cập nhập sản phẩm thành công");
            } else {
                System.out.println("Rất tiếc không có sản phẩm này để thay thế ");
            }
        }
    }

    public void deleteProduct(int id) {
        if (productList.removeIf(product -> product.getId() == id)) {
            System.out.println("Xóa thành công ID " + id);

        } else {
            System.out.println("Không tìm thấy sản phẩm muốn xóa !");

        }
    }

    public void sortAscending() {
        productList.sort((product1, product2) -> Double.compare(product1.getPrice(), product2.getPrice()));
    }


}


