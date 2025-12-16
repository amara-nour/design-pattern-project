package com.smartbooking.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.smartbooking.domain.entities.*;
import com.smartbooking.service.BookingFacade;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingFacade bookingFacade;

    public BookingController(BookingFacade bookingFacade) {
        this.bookingFacade = bookingFacade;
    }

    @PostMapping
    public Booking createBooking(@RequestParam String paymentType) {
        ServiceEntity service = new ServiceEntity();
        service.setPrice(50);
        Client client = new Client();
        return bookingFacade.book(service, client, paymentType);
    }

    @GetMapping
    public List<Booking> getAllBookings() { return bookingFacade.getAllBookings(); }

    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) { return bookingFacade.getBookingById(id); }

    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking updatedBooking) {
        return bookingFacade.updateBooking(id, updatedBooking);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingFacade.deleteBooking(id);
        return "Booking supprimé";
    }
}
