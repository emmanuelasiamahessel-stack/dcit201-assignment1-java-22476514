// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 2
public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            return fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String acStatus = "No";
        if (airConditioned) {
            acStatus = "Yes";
        }
        return super.getDetails() + " | A/C: " + acStatus;
    }
}
