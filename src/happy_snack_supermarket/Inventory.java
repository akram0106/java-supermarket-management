package happy_snack_supermarket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Inventory {
    private Map<String, InventoryItem> items = new HashMap<>();

    public InventoryItem findItem(String location) {
        return items.get(location);
    }

    public List<InventoryItem> getLowStockItems() {
        return items.values().stream()
                .filter(item -> item.getStock() < 5)
                .collect(Collectors.toList());
    }

    public void addItem(InventoryItem item) {
        items.put(item.getLocation(), item);
    }

    public List<InventoryItem> getAllItems() {
        return new ArrayList<>(items.values());
    }
}

