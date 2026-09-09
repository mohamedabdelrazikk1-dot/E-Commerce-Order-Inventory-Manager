package Model;

public class CartItem {
    private Product product;

    @Override
    public String toString() {
        return "CartItem{" +
                "product=" + product +
                ", quantity=" + quantity +
                ", subtotal" + calculateSubTotal() +
                '}';
    }

    private int quantity;
    public CartItem(Product product, int quantity) {

        this.product = product;
        this.quantity = quantity;
    }
    public Product getProduct() {
        return product;
    }
    public int getQuantity() {
       return  quantity;
    }

    public double calculateSubTotal(){

        return getProduct().getProductPrice()*quantity;
    }

   public void increaseQuantity(int quantity){
        this.quantity+=quantity;
   }
}
