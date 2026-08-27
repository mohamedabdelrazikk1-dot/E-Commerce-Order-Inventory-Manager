package org.example;

import Model.Product;
import Model.Store;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static   int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer:");
            sc.next();
        }

        return sc.nextInt();
    }

    public static   double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a number:");
            sc.next();
        }

        return sc.nextDouble();
    }
    public static String readString(Scanner sc) {
        while (true) {
            String input = sc.nextLine();

            if (input.matches("[a-zA-Z ]+")) {
                return input;
            }

            System.out.println("Invalid input. Please enter a string:");
        }
    }
    static void main() {
        Store store = new Store();
        Scanner sc = new Scanner(System.in);

while (true) {
    System.out.println("Welcome to the Store");
    System.out.println("1. Add Product\n" +
            "2. Remove Product\n" +
            "3. Display All Products\n" +
            "4. Search Product by ID\n" +
            "5. Show All Categories\n" +
            "6. Display Products Ordered by Price\n" +
            "7. Create Order\n" +
            "8. Add Item to Order\n" +
            "9. Remove Item from Order\n" +
            "10. Display Order\n" +
            "11. Add Order to the Shipping List\n" +
            "12. Ship Next Order\n" +
            "13. Cancel Order\n" +
            "14. Search Order by ID\n" +
            "15. Add Review to a Product\n" +
            "16. Show All Reviews for a Product\n" +
            "17. Remove Out-of-Stock Products\n" +
            "18. Display Orders Ordered by Total\n" +
            "19. Exit");
    System.out.println("Enter your choice:");
    int choice = sc.nextInt();
    switch (choice) {
        case 1:
            System.out.println("Enter Product ID:");
            int id = readInt(sc);
            sc.nextLine();
            System.out.println("Enter Product Name:");
            String name = readString(sc);
            System.out.println("Enter Product Price:");
            double price = readDouble(sc);
            System.out.println("Enter Product STOCK:");
            int quantity = readInt(sc);
            sc.nextLine();
            System.out.println("Enter product category:");
            String category = readString(sc);
            store.addProduct(new Product(id, name, category, price, quantity));
            break;
            case  2:
                System.out.println("Enter Product ID:");
                int productId = readInt(sc);
                store.removeProduct(productId);
                break;
                case  3:store.displayAllProducts();
                break;
                case  4:
                    System.out.println("Enter Product ID:");
                    int proID = readInt(sc);
     store.searchProduct(proID);
     break;
        case 5:store.displayAllCategories();
        break;
        case 6: store.displayProductsByPrice();
        break;
        case 7:
            System.out.println("Enter Order ID:");
            int orderID = readInt(sc);
            System.out.println("Enter Customer name");
            String customerName = readString(sc);
            store.createOrder(orderID, customerName);
            break;
            case 8:
                System.out.println("Enter Order ID:");
                int orderId = readInt(sc);
                System.out.println("Enter product ID:");
                int productID = readInt(sc);
                System.out.println("Enter Quantity:");
                int quantity1=readInt(sc);
               store.addItemToOrder(orderId,productID,quantity1);
               break;
case 9:
            System.out.println("Enter Order ID:");
            int OrderID = readInt(sc);
            System.out.println("Enter Product ID :");
            int productIDD = readInt(sc);
            store.removeItemFromOrder(OrderID,productIDD);
            break;
            case 10:
                System.out.println("Enter Order ID:");
                int orderIDD = readInt(sc);
                store.displayOrders(orderIDD);
                break;
                case 11:
                    System.out.println("Enter Order ID:");
                    int orderIDf = readInt(sc);
                    store.addOrderToShipping(orderIDf);
                    break;
                    case 12: store.shipNextOrder();
                    break;
                    case 13:
                        System.out.println("Enter Order ID:");
                        int orderID13 = readInt(sc);
                        store.cancelOrder(orderID13);
                        break;
                        case 14:
                            System.out.println("Enter Order ID:");
                            int orderID14 = readInt(sc);
                            store.searchOrderID(orderID14);
                            break;
                            case 15:
                                System.out.println("Enter product ID:");
                                int productID15 = readInt(sc);
                                System.out.println("Enter Customer name ");
                                String customerName15 = readString(sc);
                                System.out.println("Your Comment");
                                String comment15 = readString(sc);
                                store.addProductReview(productID15,customerName15,comment15);
                                break;

        case 16:
            System.out.println("Enter product ID:");
            int productID16 = readInt(sc);
            store.showAllReviewForProduct(productID16);
            break;
            case 17:store.removeOutOfStockProduct();
            break;
            case  18:store.sortOrderedByTotal();
            break;
            case 19:
            System.out.println("Thanks for Using our System");
            return;


        default:
            System.out.println("Invalid choice");
            break;


    }
}




    }
}
