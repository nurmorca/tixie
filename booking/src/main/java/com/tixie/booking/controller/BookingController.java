package com.tixie.booking.controller;

import com.tixie.booking.data.dto.BookingRequestDTO;
import com.tixie.booking.data.entity.Booking;
import com.tixie.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/booking")
public class BookingController {

    private BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/list")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PreAuthorize("hasRole('ADMIN') or @bookingSecurity.isOwner(#id, authentication.principal.id)")
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable int id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN') or @bookingSecurity.isOwner(#id, authentication.principal.id)")
    public ResponseEntity<String> getBookingStatus(@PathVariable int id) {
        return ResponseEntity.ok(bookingService.getStatusForBooking(id));
    }

    @GetMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN') or @bookingSecurity.isOwner(#id, authentication.principal.id)")
    public ResponseEntity<String> cancelBooking(@PathVariable int id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.ok("Booking canceled");
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/create")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequestDTO bookingRequestDTO) {
        return ResponseEntity.ok(bookingService.createBooking(bookingRequestDTO));
    }

    @GetMapping("{id}/confirm")
    @PreAuthorize("hasRole('ADMIN') or @bookingSecurity.isOwner(#id, authentication.principal.id)")
    public ResponseEntity<Booking> confirmBooking(@PathVariable int bookingId) {
        return ResponseEntity.ok(bookingService.confirmBooking(bookingId));
    }

    @GetMapping("{id}/attemptPayment")
    @PreAuthorize("hasRole('ADMIN') or @bookingSecurity.isOwner(#id, authentication.principal.id)")
    public ResponseEntity<String> updateLastPaymentAttemptTime(@PathVariable int id) {
        bookingService.updateLastPaymentAttemptTimeForBooking(id);
        return ResponseEntity.ok("timeUpdated");
    }
}
