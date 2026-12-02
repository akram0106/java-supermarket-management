package happy_snack_supermarket;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Branch> branches = new ArrayList<>();
    private static List<Staff> allStaff = new ArrayList<>();
    private static DeliveryService deliveryService = new DeliveryService();

    public static void main(String[] args) {
        System.out.println("=== Happy Snacks Management System ===");

        initializeSampleData();

        while (true) {
            printMainMenu();
            int choice = getIntInput("Enter your choice (0-5): ");

            switch (choice) {
                case 1:
                    manageBranches();
                    break;
                case 2:
                    manageStaff();
                    break;
                case 3:
                    manageInventory();
                    break;
                case 4:
                    manageDelivery();
                    break;
                case 5:
                    displaySystemInfo();
                    break;
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void initializeSampleData() {
        Branch Dongda = new StoreBranch("Main Branch", "Dongda");
        Dongda.operatingHours = new OperatingHours(LocalTime.of(8, 0), LocalTime.of(18, 0));
        branches.add(Dongda);

        Branch dora = new StoreBranch("Side Branch", "Dayanta");
        dora.operatingHours = new OperatingHours(LocalTime.of(9, 0), LocalTime.of(17, 0));
        branches.add(dora);

        allStaff.add(new Staff("001", "Ali", "Cashier", 1500));
        allStaff.add(new Staff("002", "Layla", "Manager", 2500));

        Dongda.addStaff(allStaff.get(0));
        dora.addStaff(allStaff.get(1));

        InventoryItem snack = new InventoryItem("OIL01", "Chips", "snack", "A1", 0.7, 10);
        InventoryItem juice = new InventoryItem("TIR01", "bing hong cha", "juice", "B2", 0.5, 4);
        Dongda.inventory.addItem(snack);
        Dongda.inventory.addItem(juice);

        deliveryService.addServiceArea("chang an");
        deliveryService.addServiceArea("dongda");
    }

    private static void printMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Manage Branches");
        System.out.println("2. Manage Staff");
        System.out.println("3. Manage Inventory");
        System.out.println("4. Manage Delivery");
        System.out.println("5. Display System Information");
        System.out.println("0. Exit");
    }

    private static void manageBranches() {
        while (true) {
            System.out.println("\n=== BRANCH MANAGEMENT ===");
            System.out.println("1. Add New Branch");
            System.out.println("2. List All Branches");
            System.out.println("3. Set Operating Hours");
            System.out.println("4. View Branch Details");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice (1-5): ");

            switch (choice) {
                case 1:
                    addNewBranch();
                    break;
                case 2:
                    listAllBranches();
                    break;
                case 3:
                    setOperatingHours();
                    break;
                case 4:
                    viewBranchDetails();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addNewBranch() {
        System.out.println("\n=== ADD NEW BRANCH ===");
        String name = getStringInput("Enter branch name: ");
        String location = getStringInput("Enter branch location (e.g., Dongda, dayanta): ");

        Branch branch = new StoreBranch(name, location);


        System.out.println("Set operating hours:");
        int openHour = getIntInput("Opening hour (0-23): ");
        int openMinute = getIntInput("Opening minute (0-59): ");
        int closeHour = getIntInput("Closing hour (0-23): ");
        int closeMinute = getIntInput("Closing minute (0-59): ");

        try {
            LocalTime opening = LocalTime.of(openHour, openMinute);
            LocalTime closing = LocalTime.of(closeHour, closeMinute);
            branch.operatingHours = new OperatingHours(opening, closing);
            branches.add(branch);
            System.out.println("Branch added successfully!");
        } catch (Exception e) {
            System.out.println("Invalid time entered: " + e.getMessage());
        }
    }

    private static void listAllBranches() {
        System.out.println("\n=== ALL BRANCHES ===");
        if (branches.isEmpty()) {
            System.out.println("No branches available.");
            return;
        }

        for (int i = 0; i < branches.size(); i++) {
            System.out.println((i+1) + ". " + branches.get(i).getBranchInfo());
            System.out.println("   Operating Hours: " + branches.get(i).operatingHours);
            System.out.println("   Staff Count: " + branches.get(i).staffList.size());
            System.out.println("   Inventory Items: " + branches.get(i).inventory.getAllItems().size());
        }
    }

    private static void setOperatingHours() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        System.out.println("Current hours: " + branches.get(branchIndex).operatingHours);
        System.out.println("Enter new operating hours:");
        int openHour = getIntInput("Opening hour (0-23): ");
        int openMinute = getIntInput("Opening minute (0-59): ");
        int closeHour = getIntInput("Closing hour (0-23): ");
        int closeMinute = getIntInput("Closing minute (0-59): ");

        try {
            LocalTime opening = LocalTime.of(openHour, openMinute);
            LocalTime closing = LocalTime.of(closeHour, closeMinute);
            branches.get(branchIndex).operatingHours = new OperatingHours(opening, closing);
            System.out.println("Operating hours updated successfully!");
        } catch (Exception e) {
            System.out.println("Invalid time entered: " + e.getMessage());
        }
    }

    private static void viewBranchDetails() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number to view details: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        Branch branch = branches.get(branchIndex);
        System.out.println("\n=== BRANCH DETAILS ===");
        System.out.println(branch.getBranchInfo());
        System.out.println("Operating Hours: " + branch.operatingHours);

        System.out.println("\nStaff:");
        if (branch.staffList.isEmpty()) {
            System.out.println("No staff assigned.");
        } else {
            for (Staff staff : branch.staffList) {
                System.out.println("- " + staff);
            }
        }

        System.out.println("\nInventory:");
        List<InventoryItem> items = branch.inventory.getAllItems();
        if (items.isEmpty()) {
            System.out.println("No inventory items.");
        } else {
            for (InventoryItem item : items) {
                System.out.println("- " + item);
            }
        }

        System.out.println("\nLow Stock Items:");
        List<InventoryItem> lowStock = branch.inventory.getLowStockItems();
        if (lowStock.isEmpty()) {
            System.out.println("No low stock items.");
        } else {
            for (InventoryItem item : lowStock) {
                System.out.println("- " + item.getName() + " (Only " + item.getStock() + " left)");
            }
        }
    }

    private static void manageStaff() {
        while (true) {
            System.out.println("\n=== STAFF MANAGEMENT ===");
            System.out.println("1. Add New Staff");
            System.out.println("2. List All Staff");
            System.out.println("3. Assign Staff to Branch");
            System.out.println("4. View Staff Details");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice (1-5): ");

            switch (choice) {
                case 1:
                    addNewStaff();
                    break;
                case 2:
                    listAllStaff();
                    break;
                case 3:
                    assignStaffToBranch();
                    break;
                case 4:
                    viewStaffDetails();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addNewStaff() {
        System.out.println("\n=== ADD NEW STAFF ===");
        String id = getStringInput("Enter staff ID: ");
        String name = getStringInput("Enter staff name: ");
        String position = getStringInput("Enter position: ");
        double salary = getDoubleInput("Enter salary: ");

        Staff staff = new Staff(id, name, position, salary);
        allStaff.add(staff);
        System.out.println("Staff added successfully!");
    }

    private static void listAllStaff() {
        System.out.println("\n=== ALL STAFF ===");
        if (allStaff.isEmpty()) {
            System.out.println("No staff available.");
            return;
        }

        for (int i = 0; i < allStaff.size(); i++) {
            System.out.println((i+1) + ". " + allStaff.get(i));
        }
    }

    private static void assignStaffToBranch() {
        listAllStaff();
        if (allStaff.isEmpty()) return;

        int staffIndex = getIntInput("Select staff number: ") - 1;
        if (staffIndex < 0 || staffIndex >= allStaff.size()) {
            System.out.println("Invalid staff selection.");
            return;
        }

        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        branches.get(branchIndex).addStaff(allStaff.get(staffIndex));
        System.out.println("Staff assigned successfully to " + branches.get(branchIndex).name);
    }

    private static void viewStaffDetails() {
        listAllStaff();
        if (allStaff.isEmpty()) return;

        int staffIndex = getIntInput("Select staff number to view details: ") - 1;
        if (staffIndex < 0 || staffIndex >= allStaff.size()) {
            System.out.println("Invalid staff selection.");
            return;
        }

        Staff staff = allStaff.get(staffIndex);
        System.out.println("\n=== STAFF DETAILS ===");
        System.out.println("Name: " + staff.name);
        System.out.println("ID: " + staff.id);
        System.out.println("Position: " + staff.position);
        System.out.println("Salary: $" + staff.salary);
        System.out.println("Bonus: $" + staff.calculateBonus());

        System.out.println("\nAssigned to branches:");
        boolean found = false;
        for (Branch branch : branches) {
            if (branch.staffList.contains(staff)) {
                System.out.println("- " + branch.name);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Not assigned to any branch.");
        }
    }

    private static void manageInventory() {
        while (true) {
            System.out.println("\n=== INVENTORY MANAGEMENT ===");
            System.out.println("1. Add Inventory Item");
            System.out.println("2. List All Inventory Items");
            System.out.println("3. Check Low Stock Items");
            System.out.println("4. Apply Discount to Item");
            System.out.println("5. Restock Item");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice (1-6): ");

            switch (choice) {
                case 1:
                    addInventoryItem();
                    break;
                case 2:
                    listInventoryItems();
                    break;
                case 3:
                    checkLowStockItems();
                    break;
                case 4:
                    applyItemDiscount();
                    break;
                case 5:
                    restockItem();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addInventoryItem() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number to add item: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        System.out.println("\n=== ADD INVENTORY ITEM ===");
        String itemId = getStringInput("Enter item ID: ");
        String name = getStringInput("Enter item name: ");
        String type = getStringInput("Enter item type: ");
        String location = getStringInput("Enter location: ");
        double price = getDoubleInput("Enter price: ");
        int stock = getIntInput("Enter stock quantity: ");

        InventoryItem item = new InventoryItem(itemId, name, type, location, price, stock);
        branches.get(branchIndex).inventory.addItem(item);
        System.out.println("Item added successfully to " + branches.get(branchIndex).name);
    }

    private static void listInventoryItems() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        List<InventoryItem> items = branches.get(branchIndex).inventory.getAllItems();
        System.out.println("\n=== INVENTORY ITEMS ===");
        if (items.isEmpty()) {
            System.out.println("No inventory items.");
        } else {
            for (InventoryItem item : items) {
                System.out.println("- " + item);
            }
        }
    }

    private static void checkLowStockItems() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        List<InventoryItem> lowStock = branches.get(branchIndex).inventory.getLowStockItems();
        System.out.println("\n=== LOW STOCK ITEMS ===");
        if (lowStock.isEmpty()) {
            System.out.println("No low stock items.");
        } else {
            for (InventoryItem item : lowStock) {
                System.out.println("- " + item.getName() + " (Only " + item.getStock() + " left)");
            }
        }
    }

    private static void applyItemDiscount() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        List<InventoryItem> items = branches.get(branchIndex).inventory.getAllItems();
        if (items.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }

        System.out.println("\nSelect item to discount:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i+1) + ". " + items.get(i).getName() + " - Current price: $" + items.get(i).getPrice());
        }

        int itemIndex = getIntInput("Enter item number: ") - 1;
        if (itemIndex < 0 || itemIndex >= items.size()) {
            System.out.println("Invalid item selection.");
            return;
        }

        double discount = getDoubleInput("Enter discount percentage (0-100): ");
        items.get(itemIndex).applyDiscount(discount);
        System.out.println("Discount applied. New price: $" + items.get(itemIndex).getPrice());
    }

    private static void restockItem() {
        listAllBranches();
        if (branches.isEmpty()) return;

        int branchIndex = getIntInput("Select branch number: ") - 1;
        if (branchIndex < 0 || branchIndex >= branches.size()) {
            System.out.println("Invalid branch selection.");
            return;
        }

        List<InventoryItem> items = branches.get(branchIndex).inventory.getAllItems();
        if (items.isEmpty()) {
            System.out.println("No items in inventory.");
            return;
        }

        System.out.println("\nSelect item to restock:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i+1) + ". " + items.get(i).getName() + " - Current stock: " + items.get(i).getStock());
        }

        int itemIndex = getIntInput("Enter item number: ") - 1;
        if (itemIndex < 0 || itemIndex >= items.size()) {
            System.out.println("Invalid item selection.");
            return;
        }

        int quantity = getIntInput("Enter restock quantity: ");
        items.get(itemIndex).restock(quantity);
        System.out.println("Restocked. New stock level: " + items.get(itemIndex).getStock());
    }

    private static void manageDelivery() {
        while (true) {
            System.out.println("\n=== DELIVERY MANAGEMENT ===");
            System.out.println("1. Add Delivery Area");
            System.out.println("2. List All Delivery Areas");
            System.out.println("3. Check Delivery Availability");
            System.out.println("4. Back to Main Menu");

            int choice = getIntInput("Enter your choice (1-4): ");

            switch (choice) {
                case 1:
                    addDeliveryArea();
                    break;
                case 2:
                    listDeliveryAreas();
                    break;
                case 3:
                    checkDeliveryAvailability();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addDeliveryArea() {
        System.out.println("\n=== ADD DELIVERY AREA ===");
        String area = getStringInput("Enter area name to add: ");
        deliveryService.addServiceArea(area);
        System.out.println("Delivery area added successfully!");
    }

    private static void listDeliveryAreas() {
        List<String> areas = deliveryService.getServiceAreas();
        System.out.println("\n=== DELIVERY AREAS ===");
        if (areas.isEmpty()) {
            System.out.println("No delivery areas defined.");
        } else {
            for (String area : areas) {
                System.out.println("- " + area);
            }
        }
    }

    private static void checkDeliveryAvailability() {
        String address = getStringInput("Enter address to check delivery availability: ");
        boolean available = deliveryService.isDeliveryAvailable(address);
        System.out.println("Delivery to " + address + " is " + (available ? "AVAILABLE" : "NOT AVAILABLE"));
    }

    private static void displaySystemInfo() {
        System.out.println("\n=== SYSTEM INFORMATION ===");
        System.out.println("Total Branches: " + branches.size());
        System.out.println("Total Staff: " + allStaff.size());

        int totalItems = 0;
        for (Branch branch : branches) {
            totalItems += branch.inventory.getAllItems().size();
        }
        System.out.println("Total Inventory Items: " + totalItems);

        System.out.println("\nDelivery Areas: " + deliveryService.getServiceAreas().size());
        System.out.println("\nCurrent Time: " + LocalTime.now());
    }


    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}