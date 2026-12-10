package com.coldchain.storage.platform.u202423775.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423775.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202423775.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202423775.storage.interfaces.rest.resources.CreateStorageBookingResource;

public class CreateStorageBookingCommandFromResourceAssembler {

    public static CreateStorageBookingCommand toCommandFromResource(
            CreateStorageBookingResource resource) {

        return new CreateStorageBookingCommand(
                resource.roomId(),
                resource.customerCode(),
                new StorageCapacity(
                        resource.requestedCapacityAmount(),
                        resource.requestedCapacityUnit()
                ),
                resource.requestedAt()
        );
    }
}