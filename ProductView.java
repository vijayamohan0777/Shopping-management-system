public class ProductView {

    // Display Single Product
    public void showProduct(Product p) {

        System.out.println("----------------------");
        System.out.println("ID    : " + p.getId());
        System.out.println("Name  : " + p.getName());
        System.out.println("Price : " + p.getPrice());
    }

    // Display Message
    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
