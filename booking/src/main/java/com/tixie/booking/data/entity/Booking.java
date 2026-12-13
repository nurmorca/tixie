package com.tixie.booking.data.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="BOOKING")
public class Booking {

    public static final String PAYMENT_EXPECTED = "PAYMENT_EXPECTED";
    public static final String ABANDONED = "ABANDONED";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="BO_ID")
    private int boId;

    @Column(name="BO_USER_ID", nullable = false)
    private int boUserId;

    @Column(name="BO_TOTAL_PRICE", nullable = false)
    private BigDecimal boTotalPrice;

    @Column(name="BO_STATUS", nullable = false, length = 80)
    private String boStatus;

    @CreationTimestamp
    @Column(name="BO_CREATED_AT", nullable = false)
    private Timestamp boCreatedAt;

    @UpdateTimestamp
    @Column(name="BO_UPDATED_AT", nullable=false)
    private Timestamp boUpdatedAt;

    @Column(name="BO_LAST_PAYMENT_ATTEMPT_AT")
    private Timestamp boLastPaymentAttemptAt;

    @OneToMany(mappedBy = "booking", fetch = FetchType.LAZY)
    @JsonManagedReference("booking-bookingItems")
    private List<BookingItems> boBookingItems;

    public List<BookingItems> getBookingItems() {
        return boBookingItems;
    }

    public void setBookingItems(List<BookingItems> bookingItems) {
        this.boBookingItems = bookingItems;
    }

    public int getBoId() {
        return boId;
    }

    public void setBoId(int boId) {
        this.boId = boId;
    }

    public int getBoUserId() {
        return boUserId;
    }

    public void setBoUserId(int boUserId) {
        this.boUserId = boUserId;
    }

    public BigDecimal getBoTotalPrice() {
        return boTotalPrice;
    }

    public void setBoTotalPrice(BigDecimal boTotalPrice) {
        this.boTotalPrice = boTotalPrice;
    }

    public String getBoStatus() {
        return boStatus;
    }

    public void setBoStatus(String boStatus) {
        this.boStatus = boStatus;
    }

    public Timestamp getBoCreatedAt() {
        return boCreatedAt;
    }

    public void setBoCreatedAt(Timestamp boCreatedAt) {
        this.boCreatedAt = boCreatedAt;
    }

    public Timestamp getBoLastPaymentAttemptAt() {
        return boLastPaymentAttemptAt;
    }

    public void setBoLastPaymentAttemptAt(Timestamp boLastPaymentAttemptAt) {
        this.boLastPaymentAttemptAt = boLastPaymentAttemptAt;
    }

    public Timestamp getBoUpdatedAt() {
        return boUpdatedAt;
    }

    public void setBoUpdatedAt(Timestamp boUpdatedAt) {
        this.boUpdatedAt = boUpdatedAt;
    }

    public List<BookingItems> getBoBookingItems() {
        return boBookingItems;
    }

    public void setBoBookingItems(List<BookingItems> boBookingItems) {
        this.boBookingItems = boBookingItems;
    }

    
}


