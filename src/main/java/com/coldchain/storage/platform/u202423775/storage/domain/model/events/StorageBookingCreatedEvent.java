package com.coldchain.storage.platform.u202423775.storage.domain.model.events;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;

public record StorageBookingCreatedEvent(
        Long bookingId,
        Long roomId,
        StorageCapacity requestedCapacity
) {
}