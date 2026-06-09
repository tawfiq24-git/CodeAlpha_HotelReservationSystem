package hotelreservationsystem;
import java.util.Scanner;

class Room {

    int roomNumber;
    String roomType;
    boolean isBooked;

    Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isBooked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Room rooms[] = {
            new Room(101, "Standard"),
            new Room(102, "Deluxe"),
            new Room(103, "Suite")
        };

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.println("\nAvailable Rooms:");

                    for(Room r : rooms) {

                        System.out.println("Room Number: " + r.roomNumber);
                        System.out.println("Room Type: " + r.roomType);

                        if(r.isBooked) {
                            System.out.println("Status: Booked");
                        }
                        else {
                            System.out.println("Status: Available");
                        }

                        System.out.println("----------------------");
                    }

                    break;

                case 2:

                    System.out.print("Enter room number to book: ");
                    int roomNo = sc.nextInt();

                    boolean found = false;

                    for(Room r : rooms) {

                        if(r.roomNumber == roomNo) {

                            found = true;

                            if(!r.isBooked) {

                                r.isBooked = true;

                                System.out.println("Room booked successfully!");
                                System.out.println("Payment Successful!");

                            }
                            else {
                                System.out.println("Room already booked!");
                            }
                        }
                    }

                    if(!found) {
                        System.out.println("Room not found!");
                    }

                    break;

                case 3:

                    System.out.println("Thank you for using Hotel Reservation System.");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while(choice != 3);

        sc.close();
    }
}


