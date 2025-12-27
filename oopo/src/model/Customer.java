package model;

import java.io.Serializable;

public class Customer implements Serializable {
    private String name;
    private String surname;
    private String phone;
    private Vehicle vehicle;
    private static final long serialVersionUID = 1L;

    public Customer(String name, String surname, String phone, Vehicle vehicle) {
        this.name = name;
        this.surname = surname;
        this.phone = phone;
        this.vehicle = vehicle;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Vehicle getVehicle() { return vehicle; }


    public String getPhone() { return phone; }
}