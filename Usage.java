import java.time.Duration;
import java.time.LocalTime;

public class Usage {

    private String userId;
    private Resource resource;

    private LocalTime startTime;
    private LocalTime endTime;

    public Usage(String userId, Resource resource, LocalTime startTime) {
        this.userId = userId;
        this.resource = resource;
        this.startTime = startTime;
    }

    public void stopUsage(LocalTime endTime) {
        this.endTime = endTime;
    }

    public double calculateBill() {

        long minutes = Duration.between(startTime, endTime).toMinutes();

        if (minutes < 0) {
            minutes += 24 * 60;
        }

        double hours = Math.ceil(minutes / 60.0);

        if (hours <= 1) {
            return resource.getFirstHourCost();
        }

        return resource.getFirstHourCost()
                + (hours - 1) * resource.getAdditionalHourCost();
    }
}