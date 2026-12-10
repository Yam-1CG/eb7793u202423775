package com.coldchain.storage.platform.u202423775.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423775.storage.domain.model.valueobjects.RoomStatus;

public class ColdRoom {

    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

}
