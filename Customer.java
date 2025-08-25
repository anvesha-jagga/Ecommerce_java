import java.io.*;
import java.util.*;

public class Customer {
    private HashMap<String, ArrayList<String>> inventory;
    private String customerName;
    private List<String> cart;

    public Customer() {
        inventory = new HashMap<>();
        inventory.put("Men", new ArrayList<>(Arrays.asList("Shirt", "Jeans", "Jacket")));
        inventory.put("Women", new ArrayList<>(Arrays.asList("Dress", "Skirt", "Blouse")));
        inventory.put("Kids", new ArrayList<>(Arrays.asList("T-shirt", "Shorts", "Sweater")));
        cart = new ArrayList<>();
    }

    public void shop() {
        Scanner sc = new Scanner(System.in);

        // Ask for customer's name
        System.out.print("Enter your name: ");
        customerName = sc.nextLine();

        System.out.println("Choose a category: Men, Women, Kids");
        String category = sc.nextLine();
        
        if (!inventory.containsKey(category)) {
            System.out.println("Invalid category! Restart and try again.");
            return;
        }

        System.out.println("Available items: " + inventory.get(category));
        System.out.println("Enter items to purchase (type 'done' when finished):");

        while (true) {
            System.out.print("Enter item name: ");
            String item = sc.nextLine();

            if (item.equalsIgnoreCase("done")) {
                break;
            }

            if (!inventory.get(category).contains(item)) {
                System.out.println("Item not available! Try again.");
            } else {
                cart.add(item);
                System.out.println(item + " added to cart!");
            }
        }

        if (!cart.isEmpty()) {
            writePurchaseToFile(category);
            System.out.println("Purchase successful! Check purchase.txt for details.");
        } else {
            System.out.println("No items selected. Exiting...");
        }
    }

    private void writePurchaseToFile(String category) {
        try (FileWriter writer = new FileWriter("purchase.txt", true)) {
            writer.write("Customer: " + customerName + " | Purchased from " + category + ": " + cart + "\n");
        } catch (IOException e) {
            System.out.println("Error writing to file!");
        }
    }
}