class Vehicle {
    String ownerName, vehicleType;
    static double registrationFee = 500;

    Vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    void displayVehicleDetails() {
        System.out.println(ownerName + " | " + vehicleType + " | Rs." + registrationFee);
    }

    static void updateRegistrationFee(double fee) {
        registrationFee = fee;
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Aman", "Car");
        Vehicle v2 = new Vehicle("Raj", "Bike");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();

        Vehicle.updateRegistrationFee(700);
        v1.displayVehicleDetails();
        v2.displayVehicleDetails();
    }
}
