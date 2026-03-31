import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class ResourceManager {

    private Resource resource;
    private Map<String, Usage> activeUsage = new HashMap<>();

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public boolean isResourceAvailable() {
        return resource.isAvailable();
    }

    public boolean isUserActive(String userId) {
        return activeUsage.containsKey(userId);
    }

    public void startService(String userId, LocalTime startTime) {

        Service service = resource.getService();

        Usage usage = new Usage(userId, resource, service, startTime);

        activeUsage.put(userId, usage);

        resource.startUsage();

        System.out.println("Usage started for user " + userId);
        System.out.println("Current users: " + resource.getCurrentUsers() + "/" + resource.getCapacity());
    }

    public void stopService(String userId, LocalTime endTime) {

        Usage usage = activeUsage.get(userId);

        if (usage == null) {
            System.out.println("No active usage found.");
            return;
        }

        usage.stopUsage(endTime);

        double bill = usage.calculateBill();

        resource.stopUsage();

        activeUsage.remove(userId);

        System.out.println("Usage stopped for user " + userId);
        System.out.println("Total bill: INR " + bill);
        System.out.println("Current users: " + resource.getCurrentUsers() + "/" + resource.getCapacity());
    }
}