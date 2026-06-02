package product_management;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Map<Integer, Product> productMap = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    editProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    displayProducts();
                    break;
                case 5:
                    filterProducts();
                    break;
                case 6:
                    totalValueOfProducts();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(prompt);
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print(prompt);
            }
        }
    }

    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = getIntInput("Enter Product ID: ");
        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Product Price: ");
        double price = getDoubleInput("Enter Product Price: ");
        productMap.put(id, new Product(id, name, price));
        System.out.println("Product added successfully.");
    }

    private static void editProduct() {
        System.out.print("Enter Product ID to edit: ");
        int id = getIntInput("Enter Product ID to edit: ");
        if (productMap.containsKey(id)) {
            System.out.print("Enter new Product Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter new Product Price: ");
            double price = getDoubleInput("Enter new Product Price: ");
            Product product = productMap.get(id);
            product.setName(name);
            product.setPrice(price);
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = getIntInput("Enter Product ID to delete: ");
        if (productMap.remove(id) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void displayProducts() {
        productMap.values().forEach(System.out::println);
    }

    private static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        productMap.values().stream()
                .filter(p -> p.getPrice() > 100)
                .forEach(System.out::println);
    }

    private static void totalValueOfProducts() {
        double total = productMap.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total value of products: " + total);
    }
}

