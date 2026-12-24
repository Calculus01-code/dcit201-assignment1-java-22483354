// Name: Ofei Alexander Kwasi
// Student ID: 22483354
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | VIP Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
