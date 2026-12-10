package com.coldchain.storage.platform.u202423775.storage.application.commands;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;

import java.time.LocalDateTime;

public record CreateStorageBookingCommand(
        Long roomId,
        String customerCode,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt
) {
}