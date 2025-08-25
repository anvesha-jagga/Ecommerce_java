import java.util.*;

public class Admin {
    private static final String SECURITY_KEY = "admin123";
    private HashMap<String, ArrayList<String>> inventory = new HashMap<>();

    public Admin() {
        inventory.put("Men", new ArrayList<>(Arrays.asList("Shirt", "Jeans", "Jacket")));
        inventory.put("Women", new ArrayList<>(Arrays.asList("Dress", "Skirt", "Blouse")));
        inventory.put("Kids", new ArrayList<>(Arrays.asList("T-shirt", "Shorts", "Sweater")));
    }

    public boolean verifyKey(String key) {
        return SECURITY_KEY.equals(key);
    }

    public void manageInventory() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nAdmin Panel - Inventory Management");
            System.out.println("1. View Items \n2. List New Item \n3. Delist Item \n4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();  

            if (choice == 1) {
                inventory.forEach((category, items) -> System.out.println(category + ": " + items));
            } else if (choice == 2) {
                System.out.print("Enter Category: ");
                String category = sc.nextLine();
                System.out.print("Enter Item Name: ");
                String item = sc.nextLine();
                inventory.get(category).add(item);
                System.out.println(item + " listed successfully!");
            } else if (choice == 3) {
                System.out.print("Enter Category: ");
                String category = sc.nextLine();
                System.out.print("Enter Item Name: ");
                String item = sc.nextLine();
                inventory.get(category).remove(item);
                System.out.println(item + " delisted successfully!");
            } else {
                System.out.println("Exiting Admin Panel...");
                break;
            }
        }
    }
}