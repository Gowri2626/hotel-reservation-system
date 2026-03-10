package model;

import java.util.Objects;
import java.util.regex.Pattern;

public class Customer {
    private final String firstName;
    private final String lastName;
    private final String email;
    private static final String EMAIL_REGEX= "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern pattern=Pattern.compile(EMAIL_REGEX);
   public Customer(String firstName,String lastName,String email){
    if(firstName==null || firstName.trim().isEmpty()){
        throw new IllegalArgumentException("First name cannot be empty.");
    }
    if(lastName==null || lastName.trim().isEmpty()){
        throw new IllegalArgumentException("Last name cannot be empty.");
    }
        if(email==null|| !pattern.matcher(email).matches()){
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    public String getFirstName(){
    return firstName;
    }
    public String getLastName(){
    return lastName;
    }
    public String getEmail(){
    return email;
    }
    @Override
    public String toString() {
         return "Customer: "+firstName+" "+lastName+", Email: "+email;
    }
    public boolean equals(Object o){
    if(this==o) return true;
    if(!(o instanceof Customer)) return false;
    Customer customer=(Customer)o;
    return email.equals(customer.email);
    }
    public int hashCode(){
    return Objects.hash(email);
    }
}
