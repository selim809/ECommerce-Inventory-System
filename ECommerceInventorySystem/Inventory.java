
import java.util.ArrayList;

public class Inventory {

    ArrayList<Product> products = new ArrayList<>();


    // Add Product
    public void addProduct(Product product) {

        products.add(product);

        System.out.println("Product Added Successfully");

    }


    // Display All Products
    public void displayAllProducts() {

        for(Product p : products) {

            p.displayProduct();

            System.out.println("----------------");

        }

    }


    // Search Product
    public void searchProduct(int id) {

        boolean found = false;

        for(Product p : products) {

            if(p.getId() == id) {

                p.displayProduct();

                found = true;

            }

        }

        if(found == false) {

            System.out.println("Product Not Found");

        }

    }


    // Remove Product
    public void removeProduct(int id) {

        boolean found = false;

        for(Product p : products) {

            if(p.getId() == id) {

                products.remove(p);

                System.out.println("Product Removed Successfully");

                found = true;

                break;

            }

        }

        if(found == false) {

            System.out.println("Product Not Found");

        }

    }


    // Update Product
    public void updateProduct(int id, double newPrice, int newQuantity) {

        boolean found = false;

        for(Product p : products) {

            if(p.getId() == id) {

                p.setPrice(newPrice);

                p.setQuantity(newQuantity);

                System.out.println("Product Updated Successfully");

                found = true;

            }

        }

        if(found == false) {

            System.out.println("Product Not Found");

        }

    }

}