import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Inventory inventory = new Inventory();

        while(true) {

            System.out.println("\n===== E-Commerce Inventory System =====");

            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Remove Product");
            System.out.println("5. Update Product");
            System.out.println("6. Exit");

            System.out.print("Choose Option: ");

            int choice = input.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = input.nextInt();

                    input.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = input.nextDouble();

                    System.out.print("Enter Product Quantity: ");
                    int quantity = input.nextInt();

                    Product product = new Product(id, name, price, quantity);

                    inventory.addProduct(product);

                    break;


                case 2:

                    inventory.displayAllProducts();

                    break;


                case 3:

                    System.out.print("Enter Product ID To Search: ");

                    int searchId = input.nextInt();

                    inventory.searchProduct(searchId);

                    break;


                case 4:

                    System.out.print("Enter Product ID To Remove: ");

                    int removeId = input.nextInt();

                    inventory.removeProduct(removeId);

                    break;


                case 5:

                    System.out.print("Enter Product ID To Update: ");

                    int updateId = input.nextInt();

                    System.out.print("Enter New Price: ");

                    double newPrice = input.nextDouble();

                    System.out.print("Enter New Quantity: ");

                    int newQuantity = input.nextInt();

                    inventory.updateProduct(updateId, newPrice, newQuantity);

                    break;


                case 6:

                    System.out.println("Program Ended");

                    return;


                default:

                    System.out.println("Invalid Choice");

            }

        }

    }

}