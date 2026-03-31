public class Resource {

    private String name;
    private int capacity;
    private int currentUsers;

    private double firstHourCost;
    private double additionalHourCost;

    public Resource(String name, int capacity, double firstHourCost, double additionalHourCost) {
        this.name = name;
        this.capacity = capacity;
        this.firstHourCost = firstHourCost;
        this.additionalHourCost = additionalHourCost;
        this.currentUsers = 0;
    }

    public boolean isAvailable() {
        return currentUsers < capacity;
    }

    public void startUsage() {
        currentUsers++;
    }

    public void stopUsage() {
        if (currentUsers > 0) {
            currentUsers--;
        }
    }

    public int getCurrentUsers() {
        return currentUsers;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getName() {
        return name;
    }

    public double getFirstHourCost() {
        return firstHourCost;
    }

    public double getAdditionalHourCost() {
        return additionalHourCost;
    }
}