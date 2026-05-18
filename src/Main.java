import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int amount;

    public Product(String name, double price, int amount) {
        this.name = name;
        this.price = price;
        this.amount = amount;
    }
}

class SuperMarket {
    String name;
    List<Product> products;

    public SuperMarket(String name, List<Product> products) {
        this.name = name;

        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.amount) {
            product.amount -= amount;
            double totalPrice = amount * product.price;

            System.out.println("You bought " + amount + " " + product.name +
                    " for " + totalPrice + " euro");
        } else {
            System.out.println("You cannot buy " + amount + " " + product.name +
                    ", we only have " + product.amount + " " + product.name + " in stock.");
        }
    }

    public void restockItem(String productName, int amount) {
        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                System.out.println(amount + " " + product.name + " added to stock in " + this.name);
                return;
            }
        }

        System.out.println(this.name + " does not sell " + productName);
    }

    public void changePrice(String productName, double newPrice) {
        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                product.price = newPrice;
                System.out.println("Price of " + product.name + " changed to " + newPrice + " euro");
                return;
            }
        }

        System.out.println(this.name + " does not sell " + productName);
    }

    public void addProduct(String name, double price, int amount) {
        products.add(new Product(name, price, amount));
        System.out.println(name + " added to " + this.name);
    }
}

class Customer {
    String name;
    SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
        System.out.println(this.name + " went to " + superMarket.name);
    }

    public void buyItem(String productName, int amount) {
        if (this.superMarket == null) {
            System.out.println("Pick a supermarket first");
            return;
        }

        for (Product product : superMarket.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                superMarket.buyItem(product, amount);
                return;
            }
        }

        System.out.println(superMarket.name + " does not sell " + productName);
    }
}

public class Main {

    public static void main(String[] args) {
        List<Product> productsAlbertHeijn = new ArrayList<>();
        productsAlbertHeijn.add(new Product("bread", 2.0, 10));
        productsAlbertHeijn.add(new Product("fruit", 1.5, 20));
        productsAlbertHeijn.add(new Product("cheese", 3.0, 5));
        productsAlbertHeijn.add(new Product("toiletpaper", 4.0, 8));

        List<Product> productsJumbo = new ArrayList<>();
        productsJumbo.add(new Product("bread", 1.8, 15));
        productsJumbo.add(new Product("fruit", 1.2, 25));
        productsJumbo.add(new Product("cheese", 2.8, 10));
        productsJumbo.add(new Product("toiletpaper", 3.5, 12));

        List<Product> productsLidl = new ArrayList<>();
        productsLidl.add(new Product("bread", 1.5, 8));
        productsLidl.add(new Product("fruit", 1.0, 30));
        productsLidl.add(new Product("cheese", 2.5, 6));
        productsLidl.add(new Product("toiletpaper", 3.0, 10));

        Map<String, SuperMarket> supermarkets = new HashMap<>();
        supermarkets.put("albert heijn", new SuperMarket("Albert Heijn", productsAlbertHeijn));
        supermarkets.put("jumbo", new SuperMarket("Jumbo", productsJumbo));
        supermarkets.put("lidl", new SuperMarket("Lidl", productsLidl));

        Customer customer = new Customer("Ali");
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            printMenu();

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    SuperMarket chosenMarket = chooseSuperMarket(scanner, supermarkets);
                    if (chosenMarket != null) {
                        customer.goToSuperMarket(chosenMarket);
                    }
                    break;

                case 2:
                    if (customer.superMarket == null) {
                        System.out.println("Pick a supermarket first");
                        break;
                    }

                    System.out.println("Which product do you want to buy from " + customer.superMarket.name + "?");
                    String productName = scanner.nextLine();

                    System.out.println("How many do you want to buy?");
                    int amount = Integer.parseInt(scanner.nextLine());

                    customer.buyItem(productName, amount);
                    break;

                case 3:
                    SuperMarket restockMarket = chooseSuperMarket(scanner, supermarkets);
                    if (restockMarket == null) {
                        break;
                    }

                    System.out.println("Which product do you want to restock in " + restockMarket.name + "?");
                    String restockProductName = scanner.nextLine();

                    System.out.println("How many do you want to add?");
                    int restockAmount = Integer.parseInt(scanner.nextLine());

                    restockMarket.restockItem(restockProductName, restockAmount);
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                case 5:
                    SuperMarket priceMarket = chooseSuperMarket(scanner, supermarkets);
                    if (priceMarket == null) {
                        break;
                    }

                    System.out.println("Which product price do you want to change?");
                    String priceProductName = scanner.nextLine();

                    System.out.println("What is the new price?");
                    double newPrice = Double.parseDouble(scanner.nextLine());

                    priceMarket.changePrice(priceProductName, newPrice);
                    break;

                case 6:
                    SuperMarket addProductMarket = chooseSuperMarket(scanner, supermarkets);
                    if (addProductMarket == null) {
                        break;
                    }

                    System.out.println("What is the name of the new product?");
                    String newProductName = scanner.nextLine();

                    System.out.println("What is the price?");
                    double productPrice = Double.parseDouble(scanner.nextLine());

                    System.out.println("How many are in stock?");
                    int productAmount = Integer.parseInt(scanner.nextLine());

                    addProductMarket.addProduct(newProductName, productPrice, productAmount);
                    break;

                case 7:
                    System.out.println("What is the name of the new supermarket?");
                    String newSuperMarketName = scanner.nextLine();

                    List<Product> newProducts = new ArrayList<>();
                    newProducts.add(new Product("bread", 2.2, 10));
                    newProducts.add(new Product("fruit", 1.7, 20));
                    newProducts.add(new Product("cheese", 3.5, 5));
                    newProducts.add(new Product("toiletpaper", 4.5, 8));

                    supermarkets.put(newSuperMarketName.toLowerCase(),
                            new SuperMarket(newSuperMarketName, newProducts));

                    System.out.println(newSuperMarketName + " added as a new supermarket.");
                    break;

                default:
                    System.out.println("This is not a valid choice.");
                    break;
            }
        }

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("==============================");
        System.out.println("1 - Choose supermarket");
        System.out.println("2 - Buy item");
        System.out.println("3 - Restock item");
        System.out.println("4 - Exit");
        System.out.println("5 - Change product price");
        System.out.println("6 - Add new product");
        System.out.println("7 - Add new supermarket");
        System.out.println("==============================");
        System.out.print("Choose an option: ");
    }

    public static SuperMarket chooseSuperMarket(Scanner scanner, Map<String, SuperMarket> supermarkets) {
        System.out.println("Which supermarket do you want?");
        System.out.println("- Albert Heijn");
        System.out.println("- Jumbo");
        System.out.println("- Lidl");

        String superMarketChoice = scanner.nextLine().toLowerCase();

        SuperMarket superMarket = supermarkets.getOrDefault(superMarketChoice, null);

        if (superMarket == null) {
            System.out.println("Supermarket not found");
        }

        return superMarket;
    }
}