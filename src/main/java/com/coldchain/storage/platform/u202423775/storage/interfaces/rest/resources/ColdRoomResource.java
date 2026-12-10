package com.coldchain.storage.platform.u202423775.storage.interfaces.rest.resources;

import java.math.BigDecimal;

public record ColdRoomResource(
        Long id,
        String roomCode,
        String locationCode,
        BigDecimal availableCapacityAmount,
        String availableCapacityUnit,
        Long activeBookingId,
        String roomStatus
) {
}