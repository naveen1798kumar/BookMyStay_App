package main.java.com.bookmystay.service;

import main.java.com.bookmystay.model.Service;
import main.java.com.bookmystay.repository.HotelRepository;

import java.util.ArrayList;
import java.util.List;

public class AddOnService {

    private HotelRepository repository;

    public AddOnService(HotelRepository repository) {
        this.repository = repository;
    }

    public void addService(String reservationId, Service service) {

        repository.getReservationServices()
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println(service.getServiceName()
                + " added to Reservation "
                + reservationId);
    }

    public void displayServices(String reservationId) {

        List<Service> services =
                repository.getReservationServices().get(reservationId);

        if (services == null || services.isEmpty()) {

            System.out.println("No Services Selected.");

            return;
        }

        System.out.println("\nServices for Reservation : "
                + reservationId);

        double total = 0;

        for (Service service : services) {

            System.out.println(service);

            total += service.getServiceCost();

        }

        System.out.println("-------------------------");

        System.out.println("Total Add-On Cost : ₹" + total);

    }

}