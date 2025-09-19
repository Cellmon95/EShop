import java.util.*;

public class Store {

    private final ArrayList<Order> orders;
    private final ArrayList<Customer> customers;

    private final Scanner scanner;


    public Store() {
        this.scanner = new Scanner(System.in);

        orders = new ArrayList<>();
        customers = new ArrayList<>();
    }

    public void start() {
        boolean running = true;
        while (running){
            running = Menu.runMenu(scanner, "----- Gör val -----", true, new ArrayList<>(Arrays.asList(
                    new MenuItem("1. Hantera Användare", 1, this::handleCustomers),
                    new MenuItem("2. Hantera katalogen", 2, this::handleProductCatalog),
                    new MenuItem("3. Handla", 3, this::handleShopping)
            )
            ));
        }
    }

    //region customer

    private void handleCustomers() {
        boolean running = true;
        while (running){
            running = Menu.runMenu(scanner, "----- Gör val -----", false, new ArrayList<>(Arrays.asList(
                    new MenuItem("1.Registrera användare", 1, this::addCustomer),
                    new MenuItem("2 Ta bort användare", 2, this::removeCustomer),
                    new MenuItem("3.Se alla användare", 3, this::displayAllCustomers)
                    )
            ));
        }
    }

    private void addCustomer() {
        System.out.println("Skriv in förnamn");
        String firstName = scanner.nextLine();

        System.out.println("Skriv in efternamn");
        String lastName = scanner.nextLine();

        System.out.println("Skriv in address");
        String address = scanner.nextLine();

        System.out.println("Skriv in Stad");
        String city = scanner.nextLine();

        System.out.println("Skriv in personnummer");
        String SSN = scanner.nextLine();

        customers.add(new Customer(firstName, lastName, address, city, SSN));

        System.out.println("Kunden har registrerats");
    }

    private void removeCustomer() {
        System.out.println("Skriv in personnummer på den du vill ta bort");
        String SSN = scanner.nextLine();

        for (Customer customer : customers){
            if (customer.getSSN().equalsIgnoreCase(SSN))
            {
                customers.remove(customer);
                System.out.println("Användaren har tagits bort");
                return;
            }
        }
        System.out.println("Användaren fins inte");
    }

    private void displaySpecificCustomer() {

//
//        for (Customer customer : customers){
//            if (customer.getSSN())
//            System.out.printf("Förnamn: %s, Efternamn %s, Adress %s, Stad %s, Personnummer: %s",
//                    customer.getFirstName(), customer.getLastName(), customer.getAddress(),
//                    customer.getCity(), customer.getSSN());
//        }
    }

    private void displayAllCustomers() {
        for (Customer customer : customers){
            System.out.printf("Förnamn: %s, Efternamn %s, Adress %s, Stad %s, Personnummer: %s%n",
                    customer.getFirstName(), customer.getLastName(), customer.getAddress(),
                    customer.getCity(), customer.getSSN());
        }
    }


    //endregion

    //region product catalog
    private void handleProductCatalog() {
        boolean running = true;
        while(running){
            running = Menu.runMenu(scanner, "----- Gör val -----", false, new ArrayList<>(Arrays.asList(
                    new MenuItem("1. Lägg till produkt", 1, this::addProduct),
                    new MenuItem("2. Ta bort produkt", 2, this::removeProduct),
                    new MenuItem("3. Visa alla produkter", 3, this::showAllProducts),
                    new MenuItem("4. Visa specific produkt", 4, this::showSpecificProduct)
                    )
            ));
        }
    }

    private void showSpecificProduct() {
        System.out.println("Skriv in UPC på produkten du vill se");
        String productUPC = scanner.nextLine();

        Product product = Catalog.getSpecific(productUPC);

        if (product == null){
            System.out.println("Finns ingen produkt med den koden");
        }
        else {
            System.out.printf("Namn: %s, Pris: %.2f, Beskrivning: %s, UPC: %s, Status: %n",
                    product.getName(), product.getPrice(), product.getDesc(), product.getUPC());
        }
    }

    private void showAllProducts() {
        System.out.println("----- Produkter i katalog -----");
        ArrayList<Product> products = Catalog.getAll();

        for (Product product : products){
            System.out.printf("Namn: %s, Pris: %.2f, Beskrivning: %s, UPC: %s, Status: %s%n",
                    product.getName(), product.getPrice(), product.getDesc(), product.getUPC(), product.getStatus());
        }
    }

    private void removeProduct() {
        System.out.println("Skriv in UPC:en på produkten du vill ta bort");
        String productUPC = scanner.nextLine();

        if (Catalog.remove(productUPC)){
            System.out.println("Produkten borttagen");
        }
        else {
            System.out.println("Ingen produkt med den UPC:en");
        }

    }

    private void addProduct() {
        System.out.println("Skriv in produktnamn");
        String productName = scanner.nextLine();

        System.out.println("Skriv in priset");
        double productPrice = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Skriv in en beskrivning");
        String productDesc = scanner.nextLine();

        System.out.println("Skriv in UPC");
        String UPC = scanner.nextLine();

        Catalog.add(new Product(productName, productPrice, productDesc, UPC, ProductStatus.AVAILABLE));

        System.out.println("Produkten har lagts till");
    }

    //endregion

    //region shopping cart

    private void handleShopping() {
        boolean running = true;
        while(running){
            running = Menu.runMenu(scanner, "----- Välkomen till varukorgen, Gör val -----", false, new ArrayList<>(Arrays.asList(
                    new MenuItem("1. Lägg till produkt", 1, this::addProductToShoppingCart),
                    new MenuItem("2. Ta bort produkt", 2, this::removeProductFromShoppingCart),
                    new MenuItem("3. Visa alla produkter", 3, this::showAllProductsInShoppingCart),
                    new MenuItem("4. Visa specific produkt", 4, this::showSpecificProduct),
                    new MenuItem("5. Beställ", 5, this::orderFromShoppingCart),
                    new MenuItem("6. Se Beställningar", 6, this::seeAllOrders)
            )
            ));
        }
    }

    private void seeAllOrders() {
        for (Order order : orders){
            System.out.printf("Order ID: %s, Status: %s, Fraktmetod: %s%n",
                    order.getOrderId(), order.getStatus(), order.getShipping());
            System.out.println("Produkter");
            for (Product product : order.getProducts()){
                System.out.printf("Namn: %s, Pris: %.2f, Beskrivning: %s, UPC: %s, Status: %s%n",
                        product.getName(), product.getPrice(), product.getDesc(), product.getUPC(), product.getStatus());
            }
        }
    }


    private void showAllProductsInShoppingCart() {
        System.out.println("----- Produkter i varukorgen -----");
        ArrayList<Product> products = ShoppingCart.getAll();

        for (Product product : products){
            System.out.printf("Namn: %s, Pris: %.2f, Beskrivning: %s, UPC: %s%n",
                    product.getName(), product.getPrice(), product.getDesc(), product.getUPC(), product.getStatus());
        }
    }

    private void removeProductFromShoppingCart() {
        System.out.println("Skriv in UPC:en för varan");
        String productUPC = scanner.nextLine();

        ShoppingCart.remove(productUPC);
    }

    private void addProductToShoppingCart() {
        System.out.println("Skriv in UPC:en för varan");
        String productUPC = scanner.nextLine();

        if (ShoppingCart.add(productUPC)) {
            System.out.println("Produkten har lagts till");
        }
        else {
            System.out.println("Fins ingen produkt med den UPC:en eller varan är inte i lager");
        }
    }

    private void showSpecificProductInShoppingCart() {
        System.out.println("Skriv in UPC på produkten du vill se");
        String productUPC = scanner.nextLine();

        Product product = ShoppingCart.getSpecific(productUPC);

        if (product == null){
            System.out.println("Finns ingen produkt med den koden");
        }
        else {
            System.out.printf("Namn: %s, Pris: %f, Beskrivning: %s, UPC: %s, Status: %n",
                    product.getName(), product.getPrice(), product.getDesc(), product.getUPC());
        }
    }

    //endregion

    //region order

    private void orderFromShoppingCart() {
        ArrayList<Product> products = ShoppingCart.getAll();

        for (Product product : products){
            System.out.printf("%S för %.2fkr%n", product.getName(), product.getPrice());
        }

        System.out.printf("Total kostnad: %skr%n", ShoppingCart.getTotalPrice());

        Menu.runMenu(scanner, "Vill du beställa", false, new ArrayList<>((Arrays.asList(
                new MenuItem("1. Ja", 1, this::handleOrder)
        ))));
    }

    private void handleOrder() {
        Shipping shipping = choseShipping();
        Payment payment = chosePayment();

        Order order = new Order(ShoppingCart.getAll(), OrderStatus.PROCESSING, shipping, payment);

        orders.add(order);
        System.out.println("Beställningen är gjord");
    }

    private Payment chosePayment() {

        System.out.println("Väl betalnings metod");
        for (int i = 0; i < PaymentMethod.values().length; i++){
            System.out.printf("%s %s%n", i + 1, PaymentMethod.values()[i]);
        }

        int paymentMethodChoice = scanner.nextInt();
        scanner.nextLine();
        PaymentMethod paymentMethod = PaymentMethod.values()[--paymentMethodChoice];


        System.out.println("Vad är ditt kortnummer");
        String cardNumber = scanner.nextLine();

        System.out.println("Vad ör din CVV");
        String CVV = scanner.nextLine();

        return new Payment(paymentMethod, cardNumber, CVV);

    }


    private Shipping choseShipping() {

        System.out.println("Välj leveransmetod");

        for (int i = 0; i < Shipping.values().length; i++){
            System.out.printf("%s. %s%n", i + 1, Shipping.values()[i].toString());
        }

        int shippingMethod = scanner.nextInt();
        scanner.nextLine();

        return Shipping.values()[--shippingMethod];

    }

    //endregion
}
