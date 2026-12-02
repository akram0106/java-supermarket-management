package happy_snack_supermarket;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

abstract class Branch {
    private static List<Branch> allBranches = new ArrayList<>();
    protected String name;
    protected String location;  // Changed from type to location
    protected OperatingHours operatingHours;
    protected List<Staff> staffList;
    protected Inventory inventory;

    public Branch(String name, String location) {
        this.name = name;
        this.location = location;
        this.staffList = new ArrayList<>();
        this.inventory = new Inventory();
        allBranches.add(this);
    }

    public abstract String getBranchInfo();

    public static List<Branch> getAllBranches() {
        return new ArrayList<>(allBranches);
    }

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public String getLocationSpecificInfo() {
        if ("Dongda".equalsIgnoreCase(location)) {
            return "(Promotions: " + getDongdaPromotions() + ")";
        } else if ("Dayanta".equalsIgnoreCase(location)) {
            return "(Warehouse Space: " + getDayantaWarehouseSpace() + " sq.ft)";
        }
        return "";
    }

    private List<String> getDongdaPromotions() {
        return Arrays.asList("Chips special offer", "Fruit Discount");
    }

    private int getDayantaWarehouseSpace() {
        return 500;
    }
}

