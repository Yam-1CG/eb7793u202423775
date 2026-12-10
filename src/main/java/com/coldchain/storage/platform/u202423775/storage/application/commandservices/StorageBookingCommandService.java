package com.coldchain.storage.platform.u202423775.storage.application.commandservices;

import com.coldchain.storage.platform.u202423775.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202423775.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423775.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202423775.shared.application.result.Result;

public interface StorageBookingCommandService {

    Result<StorageBooking, ApplicationError> handle(
            CreateStorageBookingCommand command
    );
}