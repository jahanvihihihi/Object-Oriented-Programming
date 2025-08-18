class CarRental {
    String customerName, carModel;
    int rentalDays;
    double costPerDay = 1000;

    CarRental() {
        this("Unknown", "Not Assigned", 0);
    }

    CarRental(String customerName, String carModel, int rentalDays) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
    }

    double calculateTotalCost() {
        return rentalDays * costPerDay;
    }

    void display() {
        System.out.println(customerName + " | " + carModel + " | " + rentalDays + " days | Total: Rs." + calculateTotalCost());
    }
}

public class CarRentalTest {
    public static void main(String[] args) {
        CarRental r1 = new CarRental("Aman", "Honda City", 5);
        CarRental r2 = new CarRental("Raj", "Swift", 3);

        r1.display();
        r2.display();
    }
}
