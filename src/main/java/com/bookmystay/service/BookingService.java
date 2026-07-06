package main.java.com.bookmystay.service;

import main.java.com.bookmystay.model.Reservation;

import java.util.LinkedList;
import java.util.Queue;

public class BookingService {

    private Queue<Reservation> bookingQueue;

    public BookingService() {
        bookingQueue = new LinkedList<>();
    }

    // Add booking request to queue
    public void addBookingRequest(Reservation reservation) {

        bookingQueue.offer(reservation);

        System.out.println("Booking Request Added Successfully.");
        System.out.println("Reservation ID : " + reservation.getReservationId());
        System.out.println("Guest Name     : " + reservation.getGuestName());
        System.out.println();
    }

    // Display all booking requests
    public void viewBookingQueue() {

        System.out.println("\n========== BOOKING QUEUE ==========");

        if (bookingQueue.isEmpty()) {
            System.out.println("No Booking Requests Available.");
            return;
        }

        for (Reservation reservation : bookingQueue) {
            System.out.println(reservation);
            System.out.println("----------------------------------");
        }
    }

    // Process the first booking request (FIFO)
    public Reservation processNextBooking() {

        if (bookingQueue.isEmpty()) {
            System.out.println("No Booking Requests To Process.");
            return null;
        }

        Reservation reservation = bookingQueue.poll();

        System.out.println("\nProcessing Booking Request...");
        System.out.println("Reservation ID : " + reservation.getReservationId());
        System.out.println("Guest Name     : " + reservation.getGuestName());

        return reservation;
    }

    // View first booking request without removing it
    public Reservation peekNextBooking() {

        return bookingQueue.peek();
    }

    // Queue size
    public int getQueueSize() {

        return bookingQueue.size();
    }

    // Check queue empty
    public boolean isQueueEmpty() {

        return bookingQueue.isEmpty();
    }

}