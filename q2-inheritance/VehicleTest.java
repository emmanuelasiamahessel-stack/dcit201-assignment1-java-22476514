// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = new Vehicle[4];
        fleet[0] = new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle");
        fleet[1] = new Taxi("GW-5678-23", 10.0, true);
        fleet[2] = new IntercityBus("GT-9012-22", 45, 30.0, "STC");
        fleet[3] = new VipBus("GE-3456-25", 32, 40.0, "VIP Jeoun", true);

        double distance = 20.0;
        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distance));
        }
    }
}
