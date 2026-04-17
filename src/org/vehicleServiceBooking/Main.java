package org.vehicleServiceBooking;

import org.vehicleServiceBooking.classes.Booking;
import org.vehicleServiceBooking.classes.BookingVehicleService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main{
    public static void main()  {
        System.out.println("Welcome to Vehicle Service Booking System");
        BookingVehicleService bookingVehicleService = new BookingVehicleService();
        int choice;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("1. Add Booking: Add new booking with input validation; throw InvalidBookingException if invalid. n n\n" +
                    "2. Remove Booking: Remove booking by ID; throw BookingNotFoundException if not found.\n" +
                    "3. Display All Bookings: Show all bookings by service date using Lamdba Expressions (Predicate<Booking>)\n" +
                    "4. Display Summary: Use default method to show total bookings, number of bookings per service type.\n" +
                    "5. File Handling: Save and load all bookings using ObjectOutputStream and ObjectInputStream.\n" +
                    "6. Get from File and store it in ArrayList\n"+"7. Exit");
            System.out.print("choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1 -> {
                    //add booking
                    Booking temp = getBookingObjectFromUser(sc);
                    bookingVehicleService.addBooking(temp);
                }
                case 2 -> {
                    //remove booking
                    System.out.println("Enter id to delete: ");
                    int id = sc.nextInt();
                    bookingVehicleService.removeBooking(id);
                }
                case 3 -> {
                    //Display All booking date wise
                    System.out.println("Enter date to show booking of that date: ");
                    LocalDate localDate = LocalDate.parse(sc.next());
                    bookingVehicleService.listBooking(localDate);
                }
                case 4 -> {
                    //display summary
                    System.out.println("Displaying display summary: ");
                    bookingVehicleService.displayBookingSummary();
                }
                case 5 -> {
                    //File handling
                    System.out.println("Saving in File: ");
                    try {
                        bookingVehicleService.addToFile();
                        System.out.println("Entered in file successfully called data.txt");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                case 6 -> {
                    System.out.println("Getting from file: ");
                    try{
                        bookingVehicleService.getFromFile();
                        System.out.println("Collected data successfully from data.txt");
                    }catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }
                case 7 -> {
                    System.out.println("BYE");
                }
                default -> {
                    System.out.println("Invalid Choice!");
                }
            }
        }while(choice != 7);
    }

    private static Booking getBookingObjectFromUser(Scanner sc) {
        System.out.println("Enter Name: ");
        String name = sc.next();
        System.out.println("Enter Vehicle number: ");
        int vehicleNumber = sc.nextInt();
        System.out.println("Enter Service Type: ");
        String serviceType = sc.next();
        System.out.println("Enter Service Date(YYYY-MM-DD): ");
        String date = sc.next();
        LocalDate localDate = LocalDate.parse(date);
        return new BookingVehicleService(name, vehicleNumber, localDate, serviceType);
    }
}
