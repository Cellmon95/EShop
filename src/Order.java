import java.util.ArrayList;
import java.util.PrimitiveIterator;
import java.util.UUID;

public class Order {

    private final ArrayList<Product> products;
    private OrderStatus status;
    private String orderId;
    private Shipping shipping;
    private Payment payment;


    public ArrayList<Product> getProducts() {
        return products;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Shipping getShipping() {
        return shipping;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setShipping(Shipping shipping) {
        this.shipping = shipping;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Order(ArrayList<Product> products, OrderStatus status, Shipping shipping, Payment payment) {
        this.products = products;
        this.status = status;
        this.shipping = shipping;
        this.payment = payment;

        this.orderId = UUID.randomUUID().toString();
    }

    public double getTotalPrice(){
        double totalPrice = 0;
        for (Product product : products){
            totalPrice += product.getPrice();
        }

        return totalPrice;
    }
}
