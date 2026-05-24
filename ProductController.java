import java.util.ArrayList;

public class ProductController {

    ArrayList<Product> products = new ArrayList<>();

    // 1. Add Product
    public void addProduct(Product p) {
        products.add(p);
    }

    // 2. Show Products
    public void showProducts(ProductView view) {

        if (products.isEmpty()) {
            view.showMessage("No Products Available");
            return;
        }

        for (Product p : products) {
            view.showProduct(p);
        }
    }

    // 3. Search Product
    public void searchProduct(int id, ProductView view) {

        for (Product p : products) {

            if (p.getId() == id) {
                view.showProduct(p);
                return;
            }
        }

        view.showMessage("Product Not Found");
    }

    
    public void updateProduct(int id,
                              String name,
                              double price,
                              ProductView view) {

        for (Product p : products) {

            if (p.getId() == id) {

                p.setName(name);
                p.setPrice(price);

                view.showMessage("Product Updated");
                return;
            }
        }

        view.showMessage("Product Not Found");
    }

    // 5. Delete Product
    public void deleteProduct(int id,
                              ProductView view) {

        for (Product p : products) {

            if (p.getId() == id) {

                products.remove(p);

                view.showMessage("Product Deleted");
                return;
            }
        }

        view.showMessage("Product Not Found");
    }
}