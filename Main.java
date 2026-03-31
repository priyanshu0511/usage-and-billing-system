import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ResourceManager manager = new ResourceManager();

        System.out.println("Usage and Billing System");

        System.out.print("Enter Resource Name: ");
        String resourceName = sc.nextLine();

        System.out.print("Enter Max Users Allowed: ");
        int capacity = sc.nextInt();

        System.out.print("Enter First Hour Cost: ");
        double firstHourCost = sc.nextDouble();

        System.out.print("Enter Additional Hour Cost: ");
        double additionalCost = sc.nextDouble();

        sc.nextLine();

        Resource resource = new Resource(resourceName, capacity);

        Service service = new Service("Hourly", firstHourCost, additionalCost);

        resource.addService(service);

        manager.setResource(resource);

        System.out.println("\nService Pricing:");
        System.out.println("First Hour Cost: INR " + firstHourCost);
        System.out.println("Additional Hour Cost: INR " + additionalCost + " per hour");

        while (true) {

            System.out.println("\n1 Start Usage");
            System.out.println("2 Stop Usage");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter User ID: ");
                String userId = sc.nextLine();

                if (manager.isUserActive(userId)) {
                    System.out.println("User already using the resource.");
                    continue;
                }

                if (!manager.isResourceAvailable()) {
                    System.out.println("Resource capacity full. Request rejected.");
                    continue;
                }

                System.out.print("Enter Start Time (HH:MM): ");
                String time = sc.nextLine();

                try {

                    LocalTime startTime = LocalTime.parse(time);

                    manager.startService(userId, startTime);

                } catch (Exception e) {
                    System.out.println("Invalid time format. Use HH:MM");
                }

            }

            else if (choice == 2) {

                System.out.print("Enter User ID: ");
                String userId = sc.nextLine();

                if (!manager.isUserActive(userId)) {
                    System.out.println("No active usage found for this user.");
                    continue;
                }

                System.out.print("Enter End Time (HH:MM): ");
                String time = sc.nextLine();

                try {

                    LocalTime endTime = LocalTime.parse(time);

                    manager.stopService(userId, endTime);

                } catch (Exception e) {
                    System.out.println("Invalid time format. Use HH:MM");
                }

            }

            else {

                System.out.println("Exiting...");
                break;

            }
        }

        sc.close();
    }
}