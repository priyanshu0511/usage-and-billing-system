public class Service {

    private String name;
    private double firstHourCost;
    private double additionalHourCost;

    public Service(String name, double firstHourCost, double additionalHourCost) {
        this.name = name;
        this.firstHourCost = firstHourCost;
        this.additionalHourCost = additionalHourCost;
    }

    public double getFirstHourCost() {
        return firstHourCost;
    }

    public double getAdditionalHourCost() {
        return additionalHourCost;
    }
}