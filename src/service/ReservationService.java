package service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.*;

public class ReservationService {
    private final Map<String,IRoom> rooms=new HashMap<>();
    private final Collection<Reservation> reservations=new ArrayList<>();
    private static final ReservationService instance=new ReservationService();
    private Date recommendedCheckIn;
    private Date recommendedCheckOut;
    private ReservationService(){}
    public static ReservationService getInstance(){
        return instance;
    }
    public void addRoom(IRoom room){
        if (room.getRoomNumber() == null ||
                room.getRoomNumber().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Room number cannot be empty.");
        }
        if (rooms.containsKey(room.getRoomNumber())) {
            System.out.println("Room number already exists.");
            return;
        }
        if (room.getRoomPrice() < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative.");
        }
        rooms.put(room.getRoomNumber(),room);

    }
    public IRoom getARoom(String roomID){
        return rooms.get(roomID);

    }
    public Reservation reserveARoom(Customer customer, IRoom room,Date checkInDate,Date checkOutDate){

        if (checkInDate.before(new Date())) {
            System.out.println("Cannot book in the past.");
            return null;
        }
        if (!checkOutDate.after(checkInDate)) {
            throw new IllegalArgumentException("Check-out must be after check-in.");
        }
        if(!isRoomAvailable(room,checkInDate,checkOutDate)){
           throw new IllegalArgumentException("Room is not available for selected dates.");
       }
       Reservation reservation=new Reservation(customer,room,checkInDate,checkOutDate);
       reservations.add(reservation);
       return reservation;
    }
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {

        List<IRoom> availableRooms = new ArrayList<>();

        for (IRoom room : rooms.values()) {

            boolean available = true;

            for (Reservation reservation : reservations) {

                if (reservation.getRoom().equals(room)) {

                    Date existingCheckIn = reservation.getCheckInDate();
                    Date existingCheckOut = reservation.getCheckOutDate();

                    boolean overlap =
                            checkInDate.before(existingCheckOut) &&
                                    checkOutDate.after(existingCheckIn);

                    if (overlap) {
                        available = false;
                        break;
                    }
                }
            }

            if (available) {
                availableRooms.add(room);
            }
        }


        return availableRooms;
    }


    public Collection<Reservation>getCustomersReservation(Customer customer){
        List<Reservation> customerReservations=new ArrayList<>();
        for(Reservation reservation:reservations){
            if(reservation.getCustomer().equals(customer)){
                customerReservations.add(reservation);

            }
        }
        return customerReservations;
    }
    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }
    public void printAllReservation(){
        for(Reservation reservation:reservations){
            System.out.println(reservation);
        }
    }
    private boolean isRoomAvailable(IRoom room,Date checkInDate,Date checkOutDate){
        for(Reservation reservation:reservations){
            if(reservation.getRoom().equals(room)){
                if(checkInDate.before(reservation.getCheckOutDate())
                        &&checkOutDate.after(reservation.getCheckInDate())){
                    return false;
                }
            }
        }
        return true;
    }

}
