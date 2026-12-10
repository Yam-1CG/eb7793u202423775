package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202423775.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "storage_bookings")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "customer_code", nullable = false)
    private String customerCode;

    @Column(name = "requested_capacity_amount",
            nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedCapacityAmount;

    @Column(name = "requested_capacity_unit", nullable = false)
    private String requestedCapacityUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}