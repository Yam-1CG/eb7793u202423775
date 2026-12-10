package com.coldchain.storage.platform.u202423775.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423775.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;

public class StorageBooking {

    private Long id;
    private Long roomId;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

}