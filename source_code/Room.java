class Room {
    int roomId;
    String roomType;
    double pricePerDay;
    boolean isAvailable;

    Room(int roomId, String roomType, double pricePerDay, boolean isAvailable) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.isAvailable = isAvailable;
    }

    void displayRoomDetails() {
        System.out.println("Room ID: " + roomId);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price Per Day: ₹" + pricePerDay);
        System.out.println("Available: " + isAvailable);
        System.out.println("---------------------------");
    }
}