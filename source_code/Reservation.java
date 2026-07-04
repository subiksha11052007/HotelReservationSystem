class Reservation {
    String reservationId;
    User user;
    Room room;
    int totalDays;

    Reservation(String reservationId, User user, Room room, int totalDays) {
        this.reservationId = reservationId;
        this.user = user;
        this.room = room;
        this.totalDays = totalDays;
    }

    void displayReservationDetails() {
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + user.customerName);
        System.out.println("Phone Number: " + user.phoneNumber);
        System.out.println("Room Type: " + room.roomType);
        System.out.println("Days Booked: " + totalDays);
        System.out.println("---------------------------");
    }
}