package com.tixie.booking.security;

import com.tixie.booking.repository.BookingRepository;
import org.springframework.stereotype.Component;

@Component
public class BookingSecurity {

    private final BookingRepository bookingRepository;

    public BookingSecurity(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public boolean isOwner(int bookingId, int userId) {
        return bookingRepository.findById(bookingId)
                .map(booking -> booking.getBoUserId() == userId)
                .orElse(false);
    }
}