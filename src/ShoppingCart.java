import java.util.ArrayList;
import java.util.Arrays;

public class ShoppingCart {

    private static final ArrayList<Product> products = new ArrayList<>();

    public static boolean add(String productUPC){
        Product product = Catalog.getSpecific(productUPC);

        if (product != null && product.getStatus() == ProductStatus.AVAILABLE) {
            products.add(product);
            return true;
        }
        else {
            return false;
        }
    }

    public static void remove(Product product){
        products.remove(product);
    }

    public static boolean remove(String productUPC){
        return products.removeIf(p -> p.getUPC().equalsIgnoreCase(productUPC));
    }

    public static Product getSpecific(String productUPC){
        return products.stream().filter(p -> p.getUPC().equalsIgnoreCase(productUPC))
                .findFirst()
                .orElse(null);
    }

    public static ArrayList<Product> getAll(){
        return products;
    }

    public static double getTotalPrice(){
        double totalPrice = 0;
        for (Product product : products){
            totalPrice += product.getPrice();
        }

        return totalPrice;
    }
}