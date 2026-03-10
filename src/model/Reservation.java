package model;

import java.util.Date;
import java.util.Objects;

public class Reservation {
    private final Customer customer;
    private final IRoom room;
    private final Date checkInDate;
    private final Date checkOutDate;
    public Reservation(Customer customer,IRoom room,Date checkInDate,Date checkOutDate){
        if(customer==null){
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if(room==null){
            throw new IllegalArgumentException("Room cannot be null.");
        }
        if(checkInDate==null){
            throw new IllegalArgumentException("checkInDate cannot be null.");
        }
        if(checkOutDate==null){
            throw new IllegalArgumentException("checkOutDate cannot be null.");
        }
        this.customer = customer;
        this.room = room;
        this.checkInDate = new Date(checkInDate.getTime());
        this.checkOutDate = new Date(checkOutDate.getTime());
    }
    public Customer getCustomer() {
        return customer;
    }
    public IRoom getRoom() {
        return room;
    }
    public Date getCheckInDate() {
        return new Date(checkInDate.getTime());
    }
    public Date getCheckOutDate() {
        return new Date(checkOutDate.getTime());
    }
    public String toString() {
        return "Reservation:\n"+"Customer: "+customer.getFirstName()+
                " "+customer.getLastName()+"\n"+
                "Room: "+room.getRoomNumber()+"\n"+
                "Check-in Date: "+checkInDate+"\n"+
                "Check-out Date: "+checkOutDate;
    }
    public boolean equals(Object o){
        if(this==o)
            return true;
        if(!(o instanceof Reservation)) return false;
        Reservation r=(Reservation)o;
        return customer.equals(r.customer)&&room.equals(r.room)
                && checkInDate.equals(r.checkInDate)&&checkOutDate.equals(r.checkOutDate);
    }
    public int hashCode(){
        return Objects.hash(customer,room,checkInDate,checkOutDate);
    }
}
