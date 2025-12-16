package com.smartbooking.service;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.smartbooking.domain.entities.*;
import com.smartbooking.domain.interfaces.*;
import com.smartbooking.infrastructure.payment.PaymentFactory;
import com.smartbooking.infrastructure.notification.EmailNotification;
import com.smartbooking.repository.BookingRepository;

@Service
public class BookingFacade {

    private final BookingRepository bookingRepository;

    public BookingFacade(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking book(ServiceEntity service, Client client, String paymentType) {
        PaymentMethod paymentMethod = PaymentFactory.create(paymentType);
        paymentMethod.pay(service.getPrice());

        Booking booking = new Booking();
        booking.setClient(client);
        booking.setService(service);
        booking.setDate(LocalDateTime.now());

        bookingRepository.save(booking);

        NotificationChannel notification = new EmailNotification();
        notification.notifyUser("Réservation confirmée");

        return booking;
    }

    // CRUD complet
    public List<Booking> getAllBookings() { return bookingRepository.findAll(); }
    public Booking getBookingById(Long id) { return bookingRepository.findById(id).orElse(null); }
    public Booking updateBooking(Long id, Booking updatedBooking) {
        Optional<Booking> existing = bookingRepository.findById(id);
        if (existing.isPresent()) {
            Booking b = existing.get();
            b.setDate(updatedBooking.getDate());
            b.setClient(updatedBooking.getClient());
            b.setService(updatedBooking.getService());
            return bookingRepository.save(b);
        }
        return null;
    }
    public void deleteBooking(Long id) { bookingRepository.deleteById(id); }
}
