import java.util.ArrayList;

class CartItem {
    String itemName;
    double price;
    int quantity;

    public CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}

public class ShoppingCart {
    ArrayList<CartItem> cart = new ArrayList<>();

    public void addItem(String name, double price, int quantity) {
        CartItem item = new CartItem(name, price, quantity);
        cart.add(item);
        System.out.println(name + " added to cart.");
    }

    public void removeItem(String name) {
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).itemName.equalsIgnoreCase(name)) {
                cart.remove(i);
                System.out.println(name + " removed from cart.");
                return;
            }
        }
        System.out.println(name + " not found in cart.");
    }

    public void displayTotalCost() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotalPrice();
        }
        System.out.println("Total Cost: ₹" + total);
    }

    public static void main(String[] args) {
        ShoppingCart myCart = new ShoppingCart();
        myCart.addItem("Shoes", 1200.50, 1);
        myCart.addItem("T-Shirt", 599.99, 2);
        myCart.displayTotalCost();
        myCart.removeItem("T-Shirt");
        myCart.displayTotalCost();
    }
}
