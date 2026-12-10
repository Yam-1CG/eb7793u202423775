package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StorageBookingJpaRepository
        extends JpaRepository<StorageBookingEntity, Long> {
}