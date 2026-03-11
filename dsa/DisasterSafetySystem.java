import java.util.*;

class DisasterZone {
    String name;
    String type;
    double distance;

    DisasterZone(String name, String type, double distance) {
        this.name = name;
        this.type = type;
        this.distance = distance;
    }
}

public class DisasterSafetySystem {

    static Scanner sc = new Scanner(System.in);

    static DisasterZone[] zones = {
            new DisasterZone("River Area", "Flood", 3.5),
            new DisasterZone("Forest Region", "Fire", 5.2),
            new DisasterZone("Hill Area", "Earthquake", 7.8)
    };

    static String[] safeLocations = {
            "City Hospital Shelter",
            "Central School Shelter",
            "Community Hall Shelter"
    };

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== Disaster Safety System =====");
            System.out.println("1. Detect Safe Location");
            System.out.println("2. Show Disaster Zones");
            System.out.println("3. Find Safest Route");
            System.out.println("4. Emergency Contacts");
            System.out.println("5. Disaster Alerts");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    detectSafeLocation();
                    break;

                case 2:
                    showDisasterZones();
                    break;

                case 3:
                    findSafestRoute();
                    break;

                case 4:
                    showEmergencyContacts();
                    break;

                case 5:
                    showAlerts();
                    break;

                case 6:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

    }

    // Option 1
    static void detectSafeLocation() {

        System.out.print("Enter your current location: ");
        String location = sc.nextLine();

        Random rand = new Random();
        int index = rand.nextInt(safeLocations.length);

        System.out.println("\nNearest Safe Location: " + safeLocations[index]);
        System.out.println("Distance: " + (2 + rand.nextInt(5)) + " km");
        System.out.println("Estimated Time: " + (5 + rand.nextInt(10)) + " minutes");
        System.out.println("Directions: Turn right → Go straight → Turn left");

    }

    // Option 2
    static void showDisasterZones() {

        System.out.println("\nDisaster Zones Detected:");

        for (DisasterZone z : zones) {
            System.out.println(z.type + " Zone - " + z.name +
                    " (Distance: " + z.distance + " km)");
        }

    }

    // Option 3
    static void findSafestRoute() {

        System.out.print("Enter your current location: ");
        String start = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        Random rand = new Random();

        System.out.println("\nSafest Route Found");

        int distance = 5 + rand.nextInt(10);
        int time = 10 + rand.nextInt(15);

        System.out.println("Distance: " + distance + " km");
        System.out.println("Estimated Time: " + time + " minutes");

        System.out.println("\nDirections:");
        System.out.println("Turn left");
        System.out.println("Go straight 2 km");
        System.out.println("Turn right");
        System.out.println("Reach " + destination);

    }

    // Option 4
    static void showEmergencyContacts() {

        System.out.println("\nEmergency Contacts:");

        System.out.println("Police: 100");
        System.out.println("Ambulance: 102");
        System.out.println("Fire Station: 101");
        System.out.println("Disaster Helpline: 108");

    }

    // Option 5
    static void showAlerts() {

        System.out.println("\n⚠ Disaster Alerts:");

        System.out.println("Flood warning in River Area");
        System.out.println("Forest fire detected near Hill Region");
        System.out.println("Heavy rainfall expected tonight");

    }

}
