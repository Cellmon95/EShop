import java.util.ArrayList;
import java.util.Arrays;

public class Catalog {

    private static final ArrayList<Product> products  = new ArrayList<>(Arrays.asList(
            new Product("Hörlurar", 500, "Något man kan lyssna med", "111", ProductStatus.AVAILABLE),
            new Product("Tangentbord", 799, "Mekaniskt tangentbord med RGB-belysning", "112", ProductStatus.AVAILABLE),
            new Product("Mus", 399, "Trådlös gamingmus", "113", ProductStatus.AVAILABLE),
            new Product("Skärm", 2499, "27-tums 144Hz skärm", "114", ProductStatus.AVAILABLE),
            new Product("Webbkamera", 899, "Full HD webbkamera för streaming", "115", ProductStatus.AVAILABLE),
            new Product("Mikrofon", 1299, "USB-mikrofon med hög ljudkvalitet", "116", ProductStatus.AVAILABLE),
            new Product("Extern hårddisk", 1199, "2TB extern hårddisk", "117", ProductStatus.AVAILABLE),
            new Product("Laptop", 9999, "Kraftfull laptop för arbete och spel", "118", ProductStatus.AVAILABLE),
            new Product("Surfplatta", 4999, "10-tums surfplatta med stylus", "119", ProductStatus.AVAILABLE),
            new Product("Smartklocka", 2499, "Smartwatch med pulsmätning", "120", ProductStatus.AVAILABLE)
    ));;

    public static void add(Product product){
        products.add(product);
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
        return new ArrayList<>(products);
    }
}
