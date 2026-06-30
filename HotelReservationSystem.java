import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int[] rooms = {
     101, 102, 103, 104, 105,
     106, 107, 108, 109, 110,
     111, 112, 113, 114, 115,
     116, 117, 118, 119, 120
      };
     String[] roomType = {
    "AC", "AC", "Deluxe", "Non-AC", "Suite",
    "AC", "AC", "Deluxe", "Non-AC", "Suite",
    "AC", "AC", "Deluxe", "Non-AC", "Suite",
    "AC", "AC", "Deluxe", "Non-AC", "Suite"
};

       boolean[] booked = new boolean[20];
        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                    case 1:
    System.out.println("Available Rooms:");
    for (int i = 0; i < rooms.length; i++) {
        if (!booked[i]) {
            System.out.println("Room " + rooms[i] +
                               " - " + roomType[i]);
        }
    }
    break;
                case 2:
                    System.out.print("Enter Room Number: ");
                    int room = sc.nextInt();

                    boolean found = false;
                    for (int i = 0; i < rooms.length; i++) {
                        if (rooms[i] == room) {
                            found = true;
                            if (!booked[i]) {
                                booked[i] = true;
                                System.out.println("Room Booked Successfully!");
                            } else {
                                System.out.println("Room Already Booked!");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Invalid Room Number!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Room Number to Cancel: ");
                    room = sc.nextInt();

                    found = false;
                    for (int i = 0; i < rooms.length; i++) {
                        if (rooms[i] == room) {
                            found = true;
                            if (booked[i]) {
                                booked[i] = false;
                                System.out.println("Booking Cancelled!");
                            } else {
                                System.out.println("Room Not Booked!");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Invalid Room Number!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
