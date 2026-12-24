// Name: Ofei Alexander Kwasi
// Student ID: 22483354
// Question 2: Inheritance (Transport Fares)

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company + " | Type: Intercity Bus";
    }
}
