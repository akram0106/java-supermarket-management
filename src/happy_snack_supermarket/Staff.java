package happy_snack_supermarket;

class Staff {
    String id;
    String name;
    String position;
    double salary;

    public Staff(String id, String name, String position, double salary) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public double calculateBonus() {
        return salary * 0.1;
    }

    @Override
    public String toString() {
        return name + " (" + position + ") - ID: " + id;
    }
}

