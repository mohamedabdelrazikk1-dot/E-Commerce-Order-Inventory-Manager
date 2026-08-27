package Model;

import java.util.*;
import java.util.stream.Collectors;

public class Store {
private List<Product> products=new ArrayList<>();



    private Map< Integer,Product> productsById=new HashMap<>();
    private Map<Integer,Order> allCreatedOrders=new HashMap<>();
    private Set<String> categories=new HashSet<>();
    private Queue<Order> shippingList =new LinkedList<>();
    private Map<Integer,Order> deliveredOrders=new LinkedHashMap<>();
    private List<Review> allCustomersReviews=new ArrayList<>();

    private void removeProductEveryWhere(int productId, Iterator<Product> iterator) {
        iterator.remove();
        productsById.remove(productId);
    }
   public void addProduct(Product product){
    boolean exists= productsById.containsKey(product.getProductId());
    if(!exists){
    products.add(product);
    productsById.put(product.getProductId(),product);
    categories.add(product.getCategory());
        System.out.println("Product "+product.getProductId()+" has been added successfully");
        return;
    }
       System.out.println(" can not add Product "+product.getProductId()+"  it is already exist");
   }
    public void removeProduct(int productId) {
        if (!productsById.containsKey(productId)) {
            System.out.println("Product " + productId + " does not exist");
            return;
        }

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductId() == productId) {
                removeProductEveryWhere(productId, iterator);
                System.out.println("Product " + productId + " has been removed successfully");
                return;
            }
        }
    }

   public void displayAllProducts(){
       if(products.isEmpty()){
           System.out.println("There is no products in the store");
           return;
       }
       for(Product product:products){
           System.out.println(product);

       }
   }
   public void searchProduct(int productId){
       if(productsById.isEmpty()){
           System.out.println("There is no products in the store");
           return;
       }
       boolean exists= productsById.containsKey(productId);
       if(!exists){
           System.out.println("Product "+productId+" does not exist");
           return;
       }
       Product product=productsById.get(productId);
       System.out.println("Product "+productId+" has been found successfully");
       System.out.println(product);
   }
   public void displayAllCategories(){
       if(categories.isEmpty()){
           System.out.println("There is no categories in the store");
           return;
       }
       categories.forEach(System.out::println);
   }
public void displayProductsByPrice(){
       if(products.isEmpty()){
           System.out.println("There is no products in the store");
           return;
       }
       List<Product> productsBYPrice=new ArrayList<>(products);
       Collections.sort(productsBYPrice);
       productsBYPrice.forEach(System.out::println);

}
public void createOrder(int orderID , String customerName){
boolean exist=  allCreatedOrders.containsKey(orderID);
if(!exist){
    Order order=new Order(orderID,customerName);
    allCreatedOrders.put(orderID,order);
    shippingList.add(order);
    System.out.println("Order "+orderID+" has been created successfully");
    return;
}
    System.out.println(" can not create Order with this "+orderID+" is already exist");

}
public void  addItemToOrder(int id , int productId , int quantity){
       if(allCreatedOrders.isEmpty()){
           System.out.println("There is no orders in the store");
           return;
       }
       if(productsById.isEmpty()){
           System.out.println("There is no products in the store");
           return;
       }
      if(!productsById.containsKey(productId)){
          System.out.println("Product "+productId+" does not exist");
          return;
      }
      if(!allCreatedOrders.containsKey(id)){
          System.out.println("Order "+id+" does not exist");
          return;
      }
      Product product=productsById.get(productId);
      Order order=allCreatedOrders.get(id);
      if(order.getOrderStatus()!=OrderStatus.Pending){
          System.out.println("Can not add item , order not pending");
          return;
      }
       order.addItem(new CartItem(product,quantity));
}
public void removeItemFromOrder(int orderId , int productId ){
    if(allCreatedOrders.isEmpty()){
        System.out.println("There is no orders in the store");
        return;
    }
    if(!allCreatedOrders.containsKey(orderId)){
        System.out.println("Order "+orderId+" does not exist");
        return;
    }
    Order order=allCreatedOrders.get(orderId);
    if(order.getOrderStatus()!=OrderStatus.Pending){
        System.out.println("Can not remove item , order not pending");
        return;
    }
    order.removeItem(productId);

}
public void displayOrders(int orderID){
    if(allCreatedOrders.isEmpty()){
        System.out.println("There is no orders in the store");
        return;
    }
    if(!allCreatedOrders.containsKey(orderID)){
        System.out.println("Order "+orderID+" does not exist");
        return;
    }
    Order order=allCreatedOrders.get(orderID);
    order.displayOrder();
}
public void addOrderToShipping(int orderID){
    if(allCreatedOrders.isEmpty()){
        System.out.println("There is no orders in the store");
        return;
    }
    if(!allCreatedOrders.containsKey(orderID)){
        System.out.println("Order "+orderID+" does not exist");
        return;
    }
    Order order=allCreatedOrders.get(orderID);
    if(order.getOrderStatus()!=OrderStatus.Pending){
        System.out.println("Can not add order , order is " + order.getOrderStatus());
        return;
    }
 boolean exist=   shippingList.stream().anyMatch(x->x.getOrderID()==orderID);
    if(!exist){
     boolean isEmpty=  order.getCartItems().isEmpty();
     if(isEmpty){
         System.out.println("can not add order with empty cart");
         return;
     }
        shippingList.add(order);
        order.setOrderStatus(OrderStatus.Shipped);
        System.out.println("Order "+orderID+" has been added successfully to shipping list");
        return;
    }
    System.out.println("Can not add same order twice , sorry");

}
public void shipNextOrder(){
       if(shippingList.isEmpty()){
           System.out.println("There is no orders in the store");
           return;
       }
       if(shippingList.peek().getCartItems().isEmpty()){
           System.out.println("Cannot deliver an order with an empty cart");
           return;
       }
       boolean isExist=deliveredOrders.containsKey(shippingList.peek().getOrderID());
       if(isExist){
           System.out.println("Order "+shippingList.peek().getOrderID()+" has been delivered , can not twice" );
           return;
       }
       Order order=shippingList.poll();
       order.setOrderStatus(OrderStatus.Delivered);
       deliveredOrders.put(order.getOrderID(),order);
       System.out.println("Order "+order.getOrderID()+" has been delivered successfully");

}
public void cancelOrder(int orderID){
       if(allCreatedOrders.isEmpty()){
        System.out.println("There is no orders in the store");
        return;
       }
       if(!allCreatedOrders.containsKey(orderID)){
           System.out.println("Order "+orderID+" does not exist");
           return;
       }
       Order order=allCreatedOrders.get(orderID);
       if(order.getOrderStatus()==OrderStatus.Delivered||order.getOrderStatus()==OrderStatus.Cancelled){
           System.out.println("can not cancel order, order is " + order.getOrderStatus());
           return;
       }
       if(order.getOrderStatus()==OrderStatus.Shipped) {
           order.setOrderStatus(OrderStatus.Cancelled);
           shippingList.remove(order);
           System.out.println("Order " + order.getOrderID() + " has been cancelled successfully");
           return;
       }
       if(order.getOrderStatus()==OrderStatus.Pending){
       order.setOrderStatus(OrderStatus.Cancelled);
           System.out.println("Order " + order.getOrderID() + " has been cancelled successfully");
           return;
       }
       }
       public void searchOrderID(int orderID){
           if(allCreatedOrders.isEmpty()){
               System.out.println("There is no orders in the store");

           }
           if(!allCreatedOrders.containsKey(orderID)){
               System.out.println("Order "+orderID+" does not exist");
               return;
           }
           Order order=allCreatedOrders.get(orderID);
           System.out.println("Order "+order.getOrderID()+" has been found successfully");
           order.displayOrder();
       }
       public void addProductReview( int productID, String customerName, String comment){
        if(   productsById.isEmpty()){
            System.out.println("There is no products in the store");
            return;
        }
        boolean isExist=productsById.containsKey(productID);
        if(!isExist){
            System.out.println("Product "+productID+" does not exist");
            return;
        }
        allCustomersReviews.add(new Review(productID,customerName,comment));
           System.out.println("Review added successfully , thank you");
       }
       public void showAllReviewForProduct( int productID){
       if(productsById.isEmpty()){
           System.out.println("There is no products in the store");
           return;
       }
       if(!productsById.containsKey(productID)){
           System.out.println("Product "+productID+" does not exist");
           return;
       }
       if(allCustomersReviews.isEmpty()){
           System.out.println("There is no reviews ");
           return;
       }
       boolean hasReview=allCustomersReviews.stream().anyMatch(r->r.getProductId()==productID);
       if(!hasReview){
           System.out.println("sorry , Not review for this product");
           return;

       }allCustomersReviews.stream().filter(review->review.getProductId()==productID).forEach(System.out::println);

       }
    public void removeOutOfStockProduct() {

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {

            Product product = iterator.next();

            if (product.getProductStock() == 0) {
                removeProductEveryWhere(product.getProductId(), iterator);
            }
        }
    }
    public void sortOrderedByTotal(){
        if(allCreatedOrders.isEmpty()){
            System.out.println("There is no orders in the store");
            return;
        }
        List<Order> sortedOrdered = allCreatedOrders.values().stream().sorted(Comparator.comparing(Order::getTotal)).
                collect(Collectors.toList());
        sortedOrdered.forEach(System.out::println);
    }



}



