import java.util.*;

class AddOnService {
    String serviceName;
    double cost;

    public AddOnService(String serviceName, double cost) {
        this.serviceName = serviceName;
        this.cost = cost;
    }
    @Override
    public String toString() {
        return serviceName + " (₹" + cost + ")";
    }
}
class UseCase7AddOnServiceSelection {

    private static Map<String, List<AddOnService>> reservationServices = new HashMap<>();

    public static void main(String[] args) {

        String res1 = "R101";
        String res2 = "R102";

        AddOnService breakfast = new AddOnService("Breakfast", 500);
        AddOnService airportPickup = new AddOnService("Airport Pickup", 1200);
        AddOnService extraBed = new AddOnService("Extra Bed", 800);

        addService(res1, breakfast);
        addService(res1, airportPickup);

        addService(res2, extraBed);
        addService(res2, breakfast);

        displayServices(res1);
        displayServices(res2);
    }
    public static void addService(String reservationId, AddOnService service) {
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println("Added " + service.serviceName + " to Reservation " + reservationId);
    }

    public static void displayServices(String reservationId) {
        List<AddOnService> services = reservationServices.get(reservationId);
        if (services == null || services.isEmpty()) {
            System.out.println("\nNo add-on services for Reservation " + reservationId);
            return;
        }
        System.out.println("\nServices for Reservation " + reservationId + ":");
        double totalCost = 0;
        for (AddOnService s : services) {
            System.out.println("- " + s);
            totalCost += s.cost;
        }
        System.out.println("Total Add-On Cost: ₹" + totalCost);
    }
}