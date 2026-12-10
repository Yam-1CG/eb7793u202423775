package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.mappers;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;

public class StorageBookingPersistenceMapper {

    public static StorageCapacity toStorageCapacity(
            StorageBookingEntity entity) {

        return new StorageCapacity(
                entity.getRequestedCapacityAmount(),
                entity.getRequestedCapacityUnit()
        );
    }

    public static void updateCapacity(
            StorageBookingEntity entity,
            StorageCapacity capacity) {

        entity.setRequestedCapacityAmount(capacity.amount());
        entity.setRequestedCapacityUnit(capacity.unit());
    }
}