import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        IO.println(id + " " + name + " " + price + " " + quantity);
    }
}

void main() {
    HashMap<Integer, Product> catalogue = new HashMap<>();

    
    catalogue.putIfAbsent(101, new Product(101, "Laptop", 50000, 5));
    catalogue.putIfAbsent(102, new Product(102, "Mouse", 700, 10));

    
    Product p = catalogue.get(101);

    if (p != null) {
        IO.println("Product Found:");
        p.display();
    }

   
    if (catalogue.containsKey(101)) {
        catalogue.get(101).price = 55000;
    }

    
    catalogue.remove(102);

    IO.println("All Products:");

    for (Product item : catalogue.values()) {
        item.display();
    }
}