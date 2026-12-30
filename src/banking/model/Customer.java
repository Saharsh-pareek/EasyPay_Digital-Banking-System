package banking.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Customer {


    // Declare attributes
   private final String customerId = UUID.randomUUID().toString();
   private String fullName;
   private String email;
   private String phoneNumber;
   private final LocalDate dob;
   private final LocalDateTime createdAt = LocalDateTime.now();

    // Create constructor
    public Customer(String fullName, String email, String phoneNumber, LocalDate dob){
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
    }

    // Create getter methods

    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public LocalDate getDob() {
        return dob;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}