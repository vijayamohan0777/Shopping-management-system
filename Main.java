import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        ProductController controller =
                new ProductController();

        ProductView view =
                new ProductView();

        int choice;

        do {

            System.out.println("\n===== SHOPPING MANAGEMENT =====");

            System.out.println("1. Add Product");
            System.out.println("2. Show Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    Product p =
                            new Product(id, name, price);

                    controller.addProduct(p);

                    view.showMessage("Product Added");

                    break;

                case 2:

                    controller.showProducts(view);

                    break;

                case 3:

                    System.out.print("Enter Product ID: ");

                    int sid = sc.nextInt();

                    controller.searchProduct(sid, view);

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");

                    int uid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");

                    String uname = sc.nextLine();

                    System.out.print("Enter New Price: ");

                    double uprice = sc.nextDouble();

                    controller.updateProduct(
                            uid,
                            uname,
                            uprice,
                            view
                    );

                    break;

                case 5:

                    System.out.print("Enter Product ID: ");

                    int did = sc.nextInt();

                    controller.deleteProduct(
                            did,
                            view
                    );

                    break;

                case 6:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);
        sc.close();
    }
}