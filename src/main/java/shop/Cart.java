package shop;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, Double> CATALOGUE = Map.of(
        "Pen", 2.00,
        "Notebook", 5.00,
        "Backpack", 40.00,
        "Headphones", 60.00
    );

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double SHIPPING_COST = 5.00;
    private static final double FREE_SHIPPING_THRESHOLD = 50.00;

    private final Map<String, Integer> items = new HashMap<>();
    private String discountCode = null;

    public void addItem(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Unknown item: " + item);
        }
        int newQuantity = items.getOrDefault(item, 0) + quantity;
        if (newQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException("Cannot have more than " + MAX_QUANTITY_PER_ITEM + " of " + item);
        }
        items.put(item, newQuantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getItemQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public void applyDiscountCode(String code) {
        if (code == null || (!code.equals("SAVE10") && !code.equals("SAVE20"))) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = code;
    }

    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return round(subtotal);
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(discountCode)) {
            return round(subtotal * 0.90);
        } else if ("SAVE20".equals(discountCode) && subtotal >= 100.0) {
            return round(subtotal * 0.80);
        }
        return round(subtotal);
    }

    public double getShipping() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_COST;
    }

    public double getTotal() {
        return round(getDiscountedSubtotal() + getShipping());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}