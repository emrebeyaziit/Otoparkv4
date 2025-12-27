package model;

import java.util.Date;

public class Ticket {
    private Customer customer;
    private Date entryTime;

    public Ticket(Customer customer) {
        this.customer = customer;
        this.entryTime = new Date(); // Current time
    }

    public Customer getCustomer() {
        return customer;
    }
}