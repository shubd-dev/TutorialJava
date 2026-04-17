package org.vehicleServiceBooking.interfaces;

import org.vehicleServiceBooking.classes.Booking;

import java.time.LocalDate;
import java.util.function.Predicate;

public interface BookingService {
    public void addBooking(Booking b);
    public void removeBooking(int id);
    public void listBooking(LocalDate localDate);
}
