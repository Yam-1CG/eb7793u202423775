package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202423775.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.repositories.ColdRoomJpaRepository;

public abstract class ColdRoomRepositoryAdapter
        implements ColdRoomRepository {

    protected final ColdRoomJpaRepository coldRoomJpaRepository;

    protected ColdRoomRepositoryAdapter(
            ColdRoomJpaRepository coldRoomJpaRepository) {

        this.coldRoomJpaRepository = coldRoomJpaRepository;
    }
}