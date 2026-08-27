package Model;

public class Product implements Comparable<Product> {
    private int productId;
    private String productName;
    private String category;
    private double productPrice;
    private int productStock;

    @Override
    public String toString() {
        return "------------------------------------- " +
                "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", category='" + category + '\'' +
                ", productPrice=" + productPrice +
                ", productStock=" + productStock +

                '}'+
                "----------------------------------        ";
    }

    public Product(int productId, String productName, String category, double productPrice, int productStock) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.productPrice = productPrice;
        this.productStock = productStock;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getProductStock() {
        return productStock;
    }

    public void setProductStock(int productStock) {
        this.productStock = productStock;
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.productPrice, other.productPrice);
    }
}
