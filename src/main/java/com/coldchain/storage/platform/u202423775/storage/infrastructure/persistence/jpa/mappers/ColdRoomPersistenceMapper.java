package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.mappers;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;

public class ColdRoomPersistenceMapper {

    public static StorageCapacity toStorageCapacity(
            ColdRoomEntity entity) {

        return new StorageCapacity(
                entity.getAvailableCapacityAmount(),
                entity.getAvailableCapacityUnit()
        );
    }

    public static void updateCapacity(
            ColdRoomEntity entity,
            StorageCapacity capacity) {

        entity.setAvailableCapacityAmount(capacity.amount());
        entity.setAvailableCapacityUnit(capacity.unit());
    }
}