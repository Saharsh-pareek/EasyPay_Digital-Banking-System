package banking;

import java.time.LocalDate;
import banking.model.Customer;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Saharsh Pareek", "saharshpareek@gmail.com", "7505733380" , LocalDate.of(2006, 9, 7));
        System.out.println(c1.getFullName());
        System.out.println(c1.getCustomerId());
        System.out.println(c1.getDob());
        System.out.println(c1.getEmail());
        System.out.println(c1.getPhoneNumber());
        System.out.println(c1.getCreatedAt());
    }
}
