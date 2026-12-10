package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202423775.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.repositories.StorageBookingJpaRepository;

public abstract class StorageBookingRepositoryAdapter
        implements StorageBookingRepository {

    protected final StorageBookingJpaRepository storageBookingJpaRepository;

    protected StorageBookingRepositoryAdapter(
            StorageBookingJpaRepository storageBookingJpaRepository) {

        this.storageBookingJpaRepository = storageBookingJpaRepository;
    }
}