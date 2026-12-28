// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q2-Inheritance

public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5, "Circle - Madina"),
            new Taxi("GT-5678-23", 10, true),
            new IntercityBus("AS-9012-22", 45, 20, "STC"),
            new VipBus("GW-3456-24", 30, 30, "STC", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
            System.out.println();
        }
    }
}