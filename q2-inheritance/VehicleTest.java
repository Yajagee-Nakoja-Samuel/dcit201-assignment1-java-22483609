// YajageeNakoja Samuel-22483609- question.2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GT-5678-23", 8.00, true),
            new IntercityBus("AS-2468-22", 45, 20.00, "STC"),
            new VipBus("GW-1357-25", 30, 30.00, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
