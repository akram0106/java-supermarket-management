package happy_snack_supermarket;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class DeliveryService implements Deliverable {
    private Set<String> serviceAreas = new HashSet<>();

    @Override
    public boolean isDeliveryAvailable(String address) {
        return serviceAreas.contains(address);
    }

    public void addServiceArea(String area) {
        serviceAreas.add(area);
    }

    public List<String> getServiceAreas() {
        return new ArrayList<>(serviceAreas);
    }
}

