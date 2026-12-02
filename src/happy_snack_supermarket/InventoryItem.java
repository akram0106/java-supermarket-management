package happy_snack_supermarket;

class InventoryItem {
    private String itemId;
    private String name;
    private String type;
    private String location;
    private double price;
    private int stock;

    public InventoryItem(String itemId, String name, String type, String location, double price, int stock) {
        this.itemId = itemId;
        this.name = name;
        this.type = type;
        this.location = location;
        this.price = price;
        this.stock = stock;
    }

    public void applyDiscount(double percentage) {
        this.price *= (1 - percentage/100);
    }

    public void restock(int quantity) {
        this.stock += quantity;
    }

    public String getLocation() { return location; }
    public int getStock() { return stock; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getType() { return type; }
    public String getItemId() { return itemId; }

    @Override
    public String toString() {
        return name + " (" + type + ") - ID: " + itemId + " - Location: " + location +
                " - Price: $" + price + " - Stock: " + stock;
    }
}

