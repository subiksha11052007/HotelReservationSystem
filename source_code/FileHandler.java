import java.io.FileWriter;
import java.io.IOException;

class FileHandler {

    void saveReservation(Reservation reservation) {
        try {
            FileWriter writer = new FileWriter(
                "source_code/database/reservation_records.txt", true
            );

            writer.write("Reservation ID: " + reservation.reservationId + "\n");
            writer.write("Customer Name: " + reservation.user.customerName + "\n");
            writer.write("Phone Number: " + reservation.user.phoneNumber + "\n");
            writer.write("Room Type: " + reservation.room.roomType + "\n");
            writer.write("Days Booked: " + reservation.totalDays + "\n");
            writer.write("----------------------------------\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving reservation.");
        }
    }
}