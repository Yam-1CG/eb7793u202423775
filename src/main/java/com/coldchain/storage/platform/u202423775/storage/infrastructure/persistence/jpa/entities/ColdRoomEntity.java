package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "cold_rooms")
@Getter
@Setter
@NoArgsConstructor
public class ColdRoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_code", nullable = false, unique = true)
    private String roomCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Column(name = "available_capacity_amount",
            nullable = false, precision = 15, scale = 2)
    private BigDecimal availableCapacityAmount;

    @Column(name = "available_capacity_unit", nullable = false)
    private String availableCapacityUnit;

    @Column(name = "active_booking_id")
    private Long activeBookingId;

    @Version
    private Long version;
}