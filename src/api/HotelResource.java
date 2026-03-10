package api;

import model.Customer;
import model.IRoom;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.Date;

public class HotelResource {
    private static final HotelResource instance= new HotelResource();
    private final CustomerService customerService= CustomerService.getInstance();
    private final ReservationService reservationService= ReservationService.getInstance();

    private HotelResource(){}
    public static HotelResource getInstance(){
        return instance;
    }
    public void createACustomer(String email,String firstName,String lastName){
        customerService.addCustomer(email,firstName,lastName);
    }
    public Customer getCustomer(String email){
        return customerService.getCustomer(email);
    }
    public IRoom getRoom(String roomNumber){
        return reservationService.getARoom(roomNumber);

    }
    public Collection<IRoom> findARoom(Date checkIn, Date checkOut){
        return reservationService.findRooms(checkIn,checkOut);
    }
    public Reservation bookARoom(Customer customer,IRoom room,Date checkIn, Date checkOut){
        return reservationService.reserveARoom(customer,room,checkIn,checkOut);
    }
    public Collection<Reservation> getCustomersReservations(String email){
        Customer customer= customerService.getCustomer(email);
        if(customer == null){
            throw new RuntimeException("Customer not found");
        }
        return reservationService.getCustomersReservation(customer);
    }
}
