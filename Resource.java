import java.util.ArrayList;
import java.util.List;

public class Resource {

    private String name;
    private int capacity;
    private int currentUsers;

    private List<Service> services;

    public Resource(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.currentUsers = 0;
        services = new ArrayList<>();
    }

    public void addService(Service service) {
        services.add(service);
    }

    public Service getService() {
        return services.get(0);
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
}