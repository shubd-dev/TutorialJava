package org.vehicleServiceBooking.classes;

import org.vehicleServiceBooking.Exceptions.BookingNotFoundException;
import org.vehicleServiceBooking.interfaces.BookingService;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class BookingVehicleService extends Booking implements BookingService {
    private static int bookingId = 0;
    public List<Booking> bookingList = new ArrayList<>();

    public BookingVehicleService(String customerName, int vehicleNumber, LocalDate serviceDate, String serviceType) {
        super(++bookingId, customerName, vehicleNumber, serviceDate, serviceType);
    }

    public BookingVehicleService() {
    }

    @Override
    public void addBooking(Booking b) {
        bookingList.add(b);
    }

    @Override
    public void removeBooking(int id) throws BookingNotFoundException {
        for(Booking b: bookingList){
            if(b.getBookingID() == id){
                bookingList.remove(b);
                return;
            }
        }
        throw new BookingNotFoundException("Booking Not Found");
    }
    public Predicate<Booking> filtered(LocalDate date){
        Predicate<Booking> display = s -> s.getServiceDate().equals(date);
        return display;
    }

    @Override
    public void listBooking(LocalDate localDate) {
        Predicate<Booking> predicate = filtered(localDate);
        bookingList.stream()
                .filter(predicate)
                .forEach(System.out::println);

    }

    @Override
    int calculateServiceCost() {
        switch (getServiceType()){
            case SERVICE -> {
                return 500;
            }
            case REPAIR -> {
                return 1000;
            }
            case CLEANING -> {
                return 1500;
            }
            default -> {
                return 0;
            }
        }
    }

    public void addToFile() throws IOException {
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("./data.txt"));
        objectOutputStream.writeObject(bookingList);
        System.out.println("File Added Successfully");
    }

    public void getFromFile() throws IOException, ClassNotFoundException {
        bookingList.clear();
        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("./data.txt"));
        Object o = objectInputStream.readObject();
        bookingList = (List<Booking>) o;
        System.out.println("Read from file successfully");

    }


    public void displayBookingSummary(){
//       Default method: displayBookingSummary() – displays total bookings and count by service type.

        long repairCount = 0;
        long serviceCount = 0;
        long cleaningCount = 0;
        Predicate<Booking> countRepair = s->s.getServiceType() == ServiceType.valueOf("REPAIR");
        repairCount = bookingList.stream().filter(countRepair).count();
        Predicate<Booking> countService = s->s.getServiceType() == ServiceType.valueOf("SERVICE");
        serviceCount = bookingList.stream().filter(countService).count();
        Predicate<Booking> countCleaning = s->s.getServiceType() == ServiceType.valueOf("CLEANING");
        cleaningCount = bookingList.stream().filter(countRepair).count();


        System.out.println("Repair Count : "+repairCount);
        System.out.println("Service Count : "+serviceCount);
        System.out.println("Cleaning Count : "+cleaningCount);
        System.out.println("Total count: ");
        System.out.println(repairCount+serviceCount+cleaningCount);

    }
}
