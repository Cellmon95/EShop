public class Product {
    private String name;
    private double price;
    private String desc;
    private String UPC;
    private ProductStatus status;

    public String getUPC() {
        return UPC;
    }

    public void setUPC(String UPC) {
        this.UPC = UPC;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public Product(String name, double price, String desc, String UPC, ProductStatus status) {
        this.name = name;
        this.price = price;
        this.desc = desc;
        this.UPC = UPC;
        this.status = status;
    }
}
