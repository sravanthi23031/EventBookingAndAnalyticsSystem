package com.SpringFrame.EventBookingSystem.Service;

import com.SpringFrame.EventBookingSystem.model.Booking;
import java.util.List;

public interface BookingService {

    Booking bookTickets(Long eventId, Long userId, int tickets);

    List<Booking> getBookingsByUser(Long userId);

    List<Object[]> getBookingCountByEvent();

    List<Object[]> getRevenueByEvent();

    List<Object[]> getTopSellingEvent();

    List<Object[]> getBookingsByUserReport();
}