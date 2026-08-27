package Model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderID;
    private String customerName;
    private double total;

    private OrderStatus orderStatus;
    private List<CartItem> cartItems = new ArrayList<>() ;

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getTotal() {
        return total;
    }

    public void calculateTotal() {
        double total=0;
        for (CartItem cartItem : cartItems) {
            total=total+ cartItem.calculateSubTotal();
        }
        this.total = total;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public Order(int orderID, String customerName) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.orderStatus = OrderStatus.Pending;

    }


    public void addItem(CartItem cartItem) {

        for (CartItem item : cartItems) {
            if (item.getProduct().getProductId()
                    == cartItem.getProduct().getProductId()) {
                item.increaseQuantity(cartItem.getQuantity());
                calculateTotal();
                return;
            }
        }

        cartItems.add(cartItem);
        calculateTotal();
    }
    public void removeItem( int productID ){

            if(cartItems.isEmpty()){
                System.out.println("No items in this order");
                return;
            }
          boolean removed= cartItems.removeIf(
                  cartItem -> cartItem.getProduct().getProductId() == productID
          );
          if(removed){
              calculateTotal();
              System.out.println("Item removed from this order");
          }
          else {
              System.out.println("No items in this order");
          }


    }
    public void displayOrder() {

        System.out.println("Order ID: " + orderID);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Order Status: " + orderStatus);

        System.out.println("Items:");

        for (CartItem cartItem : cartItems) {
            System.out.println("Product: " + cartItem.getProduct().getProductName());
            System.out.println("Quantity: " + cartItem.getQuantity());
            System.out.println("Subtotal: " + cartItem.calculateSubTotal());
            System.out.println("--------------------");
        }

        System.out.println("Final Total: " + total);
    }




}
