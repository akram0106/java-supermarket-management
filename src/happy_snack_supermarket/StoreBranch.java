package happy_snack_supermarket;

class StoreBranch extends Branch {
    public StoreBranch(String name, String location) {
        super(name, location);
    }

    @Override
    public String getBranchInfo() {
        return name + " (" + location + " Branch) " + getLocationSpecificInfo();
    }
}

