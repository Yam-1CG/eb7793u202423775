package com.coldchain.storage.platform.u202423775.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202423775.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202423775.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202423775.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202423775.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202423775.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202423775.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202423775.shared.application.result.Result;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class StorageBookingCommandServiceImpl
        implements StorageBookingCommandService {

    protected final ColdRoomRepository coldRoomRepository;
    protected final StorageBookingRepository storageBookingRepository;

    @Override
    public abstract Result<StorageBooking, ApplicationError> handle(
            CreateStorageBookingCommand command
    );
}