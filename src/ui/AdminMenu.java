package ui;

import api.AdminResource;
import model.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    private static final AdminResource adminResource =
            AdminResource.getInstance();

    private static final Scanner scanner = new Scanner(System.in);

    public static void start() {

        boolean keepRunning = true;

        while (keepRunning) {
            displayAdminMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    seeAllCustomers();
                    break;


                case "2":
                    seeAllRooms();
                    break;

                case "3":
                    seeAllReservations();
                    break;

                case "4":
                    addRoom();
                    break;

                case "5":
                    keepRunning = false;
                    System.out.println("Returning to Main Menu...");

                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void displayAdminMenu() {
        System.out.println("\nAdmin Menu");
        System.out.println("1. See all Customers");
        System.out.println("2. See all Rooms");
        System.out.println("3. See all Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main Menu");
        System.out.println("Enter your choice:");
    }
    private static void seeAllCustomers() {

        Collection<Customer> customers = adminResource.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            for (Customer customer : customers) {
                System.out.println(customer);
            }
        }
    }
    private static void seeAllRooms() {

        Collection<IRoom> rooms = adminResource.getAllRooms();

        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
        } else {
            for (IRoom room : rooms) {
                System.out.println(room);
            }
        }
    }
    private static void seeAllReservations() {

        adminResource.displayAllReservations();
    }
    private static void addRoom() {



        try {

            System.out.println("Enter room number:");
            String roomNumber = scanner.nextLine();

            if (roomNumber.isEmpty()) {
                System.out.println("Room number cannot be empty.");
                return;
            }

        System.out.println("Enter price (enter 0 for free room):");
        double price;

        try {
            price = Double.parseDouble(scanner.nextLine());
            if (price < 0) {
                System.out.println("Price cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return;
        }

        System.out.println("Enter room type (SINGLE/DOUBLE):");
        RoomType roomType;


        try {
            roomType = RoomType.valueOf(scanner.nextLine().toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid room type.");
            return;
        }


        IRoom room;
        if (price == 0) {
            room = new FreeRoom(roomNumber, roomType);
        } else {
            room = new Room(roomNumber, price, roomType);
        }
            List<IRoom> rooms = new ArrayList<>();
        rooms.add(room);
        adminResource.addRoom(rooms);

        System.out.println("Room added successfully.");
    }
        catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

}
