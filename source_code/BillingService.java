class BillingService {

    double calculateTotalAmount(Room room, int days) {
        double total = room.pricePerDay * days;
        return total;
    }
}