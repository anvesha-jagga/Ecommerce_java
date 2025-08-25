import java.util.*;

public class EcommerceApp {
    static Scanner sc = new Scanner(System.in);
    static Admin admin = new Admin();
    static Customer customer = new Customer();

    public static void main(String[] args) {
        System.out.println("** Welcome to E-Commerce Clothing Platform **");
        System.out.print("Are you an Admin or a Customer? (Enter A/C): ");
        char userType = sc.next().charAt(0);

        if (userType == 'A') {
            System.out.print("Enter Admin Security Key: ");
            String key = sc.next();
            if (admin.verifyKey(key)) {
                admin.manageInventory();
            } else {
                System.out.println("Invalid Security Key! Access Denied.");
            }
        } else if (userType == 'C') {
            customer.shop();
        } else {
            System.out.println("Invalid selection! Please restart.");
        }
    }
}