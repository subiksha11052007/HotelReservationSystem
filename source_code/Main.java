import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Room> roomList = new ArrayList<>();
        ArrayList<Reservation> reservationList = new ArrayList<>();

        BillingService billingService = new BillingService();
        FileHandler fileHandler = new FileHandler();

        roomList.add(new Room(101, "Standard", 1500, true));
        roomList.add(new Room(102, "Deluxe", 2500, true));
        roomList.add(new Room(103, "Suite", 4000, true));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    for (Room room : roomList) {
                        room.displayRoomDetails();
                    }
                    break;

                case 2:
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter Room ID: ");
                    int roomId = scanner.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int days = scanner.nextInt();

                    boolean roomFound = false;

                    for (Room room : roomList) {
                        if (room.roomId == roomId && room.isAvailable) {

                            User user = new User(name, phone);

                            String reservationId =
                                    "RES" + (reservationList.size() + 1);

                            Reservation reservation =
                                    new Reservation(reservationId, user, room, days);

                            reservationList.add(reservation);

                            room.isAvailable = false;

                            double totalAmount =
                                    billingService.calculateTotalAmount(room, days);

                            System.out.println("Reservation Successful!");
                            System.out.println("Total Bill: ₹" + totalAmount);

                            fileHandler.saveReservation(reservation);

                            roomFound = true;
                            break;
                        }
                    }

                    if (!roomFound) {
                        System.out.println("Room not available.");
                    }

                    break;

                case 3:
                    if (reservationList.isEmpty()) {
                        System.out.println("No reservations found.");
                    } else {
                        for (Reservation reservation : reservationList) {
                            reservation.displayReservationDetails();
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        scanner.close();
    }
}