package ui;

import api.HotelResource;
import model.Customer;
import model.IRoom;
import model.Reservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {
    private static final HotelResource hotelResource = HotelResource.getInstance();
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        start();
    }
    public static void start() {
        boolean keepRunning = true;
        while (keepRunning) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    findAndReserveRoom();
                    break;
                    case "2":
                        seeReservations();
                        break;
                        case "3":
                            createAccount();
                            break;
                            case "4":
                                AdminMenu.start();
                                break;
                                case "5":
                                    keepRunning = false;
                                    System.out.println("Exiting application....");
                                    break;
                                    default:
                                        System.out.println("Invalid choice");
            }
        }
    }
    private static void printMenu() {
        System.out.println("\nMain Menu");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
        System.out.println("Enter your choice:");
    }
    private static void findAndReserveRoom() {

        System.out.println("Enter check-in date (mm/dd/yyyy): ");
        String checkInString = scanner.nextLine();

        System.out.println("Enter check-out date (mm/dd/yyyy): ");
        String checkOutString = scanner.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        sdf.setLenient(false);

        Date checkInDate;
        Date checkOutDate;

        try {
            checkInDate = sdf.parse(checkInString);
            checkOutDate = sdf.parse(checkOutString);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Use MM/dd/yyyy.");
            return;
        }

        if (!checkOutDate.after(checkInDate)) {
            System.out.println("Check-out date must be after check-in date.");
            return;
        }

        Collection<IRoom> rooms =
                hotelResource.findARoom(checkInDate, checkOutDate);

        if (rooms.isEmpty()) {

            System.out.println("No rooms available for selected dates.");
            System.out.println("Searching for rooms 7 days later...");

            Calendar cal = Calendar.getInstance();

            cal.setTime(checkInDate);
            cal.add(Calendar.DATE, 7);
            Date newCheckIn = cal.getTime();

            cal.setTime(checkOutDate);
            cal.add(Calendar.DATE, 7);
            Date newCheckOut = cal.getTime();

            rooms = hotelResource.findARoom(newCheckIn, newCheckOut);

            if (!rooms.isEmpty()) {

                System.out.println("Recommended dates:");
                System.out.println("Check-in: " + newCheckIn);
                System.out.println("Check-out: " + newCheckOut);

                // IMPORTANT: update booking dates
                checkInDate = newCheckIn;
                checkOutDate = newCheckOut;

            } else {
                System.out.println("No rooms available for recommended dates.");
                return;
            }
        }

        for (IRoom room : rooms) {
            System.out.println(room);
        }

        System.out.println("Do you want to book a room? (yes/no)");
        if (!scanner.nextLine().equalsIgnoreCase("yes")) {
            return;
        }

        System.out.println("Enter your email:");
        String email = scanner.nextLine();

        Customer customer = hotelResource.getCustomer(email);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Enter room number:");
        String roomNumber = scanner.nextLine();

        IRoom room = hotelResource.getRoom(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        try {
            Reservation reservation =
                    hotelResource.bookARoom(customer, room, checkInDate, checkOutDate);

            System.out.println("Reservation successful");
            System.out.println(reservation);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void seeReservations() {
        System.out.println("Enter your email:");
        String email = scanner.nextLine();

        Collection<Reservation> reservations =
                hotelResource.getCustomersReservations(email);

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }
    private static void createAccount() {
        try{
        System.out.println("First Name:");
        String firstName = scanner.nextLine();

        System.out.println("Last Name:");
        String lastName = scanner.nextLine();

        System.out.println("Email (format: name@domain.com):");
        String email = scanner.nextLine();

        hotelResource.createACustomer(email, firstName, lastName);

        System.out.println("Account created successfully.");
    }
        catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please enter a valid email address.");
        }
    }

    private static Date parseDate(String input)
            throws ParseException {

        return new SimpleDateFormat("MM/dd/yyyy")
                .parse(input);
    }
}
