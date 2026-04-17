package org.vehicleServiceBooking.classes;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Booking implements Serializable {
    private int bookingID;
    private String CustomerName;
    private int vehicleNumber;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return bookingID == booking.bookingID && vehicleNumber == booking.vehicleNumber && Objects.equals(CustomerName, booking.CustomerName) && Objects.equals(serviceDate, booking.serviceDate) && serviceType == booking.serviceType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingID, CustomerName, vehicleNumber, serviceDate, serviceType);
    }

    private LocalDate serviceDate;
    private ServiceType serviceType;

    public Booking() {
    }

    public Booking(int bookingID, String customerName, int vehicleNumber, LocalDate serviceDate, String serviceType) {
        this.bookingID = bookingID;
        CustomerName = customerName;
        this.vehicleNumber = vehicleNumber;
        this.serviceDate = serviceDate;
        try {
            this.serviceType = ServiceType.valueOf(serviceType.toUpperCase());
        } catch (Exception e){
            System.out.println("Invalid Service type should be (SERVICE, CLEANING, REPAIR");
        }
    }

    public ServiceType getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = ServiceType.valueOf(serviceType);
    }

    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) throws Exception {
        if(bookingID < 0)
            throw new Exception("Invalid Booking ID");
        this.bookingID = bookingID;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public int getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(int vehicleNumber) throws Exception {
        if(vehicleNumber < 0){
            throw new Exception("Invalid Vehicle number");
        }
        this.vehicleNumber = vehicleNumber;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        try {
            this.serviceDate = serviceDate;
        } catch (DateTimeException e){
            System.out.println("Invalid Date");
        }
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingID=" + bookingID +
                ", CustomerName='" + CustomerName + '\'' +
                ", vehicleNumber=" + vehicleNumber +
                ", serviceDate=" + serviceDate +
                '}';
    }

    abstract int calculateServiceCost();
}