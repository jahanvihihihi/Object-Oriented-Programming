class HotelBooking {
    String guestName, roomType;
    int nights;

    HotelBooking() {
        this("Unknown", "Standard", 1);
    }

    HotelBooking(String guestName, String roomType, int nights) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    HotelBooking(HotelBooking b) {
        this.guestName = b.guestName;
        this.roomType = b.roomType;
        this.nights = b.nights;
    }

    void display() {
        System.out.println(guestName + " | " + roomType + " | " + nights + " nights");
    }
}

public class HotelTest {
    public static void main(String[] args) {
        HotelBooking b1 = new HotelBooking();
        HotelBooking b2 = new HotelBooking("Aman", "Deluxe", 3);
        HotelBooking b3 = new HotelBooking(b2);
        b1.display();
        b2.display();
        b3.display();
    }
}
