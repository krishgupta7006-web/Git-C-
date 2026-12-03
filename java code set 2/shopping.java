import java.util.HashMap;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

class ShoppingCart {
    private HashMap<Integer, CartItem> cart = new HashMap<>();

    void addProduct(Product p, int quantity) {
        if (quantity <= 0) {
            IO.println("Invalid Quantity");
            return;
        }

        if (cart.containsKey(p.id)) {
            cart.get(p.id).quantity += quantity;
        } else {
            cart.put(p.id, new CartItem(p, quantity));
        }
    }

    void updateQuantity(int id, int quantity) {
        if (quantity <= 0) {
            IO.println("Invalid Quantity");
        } else if (cart.containsKey(id)) {
            cart.get(id).quantity = quantity;
        }
    }

    void removeProduct(int id) {
        cart.remove(id);
    }

    void displayCart() {
        double total = 0;

        IO.println("Product    Quantity    Amount");

        for (CartItem item : cart.values()) {
            double amount = item.product.price * item.quantity;

            IO.println(item.product.name + "    " +
                       item.quantity + "    " + amount);

            total += amount;
        }

        double discount = 0;

        if (total >= 5000) {
            discount = total * 0.10;
        } else if (total >= 1000) {
            discount = total * 0.05;
        }

        IO.println("------------------------------");
        IO.println("Subtotal: " + total);
        IO.println("Discount: " + discount);
        IO.println("Final Amount: " + (total - discount));
    }
}

void main() {
    ShoppingCart cart = new ShoppingCart();

    Product p1 = new Product(101, "Keyboard", 800);
    Product p2 = new Product(102, "Mouse", 700);

    cart.addProduct(p1, 2);
    cart.addProduct(p2, 1);

    cart.displayCart();

    cart.updateQuantity(102, 2);


    IO.println("\nUpdated Cart:");

    cart.displayCart();
}