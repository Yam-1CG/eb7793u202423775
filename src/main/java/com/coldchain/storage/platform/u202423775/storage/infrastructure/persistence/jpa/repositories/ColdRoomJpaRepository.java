package com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202423775.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ColdRoomJpaRepository
        extends JpaRepository<ColdRoomEntity, Long> {

    Optional<ColdRoomEntity> findByRoomCode(String roomCode);

    boolean existsByRoomCode(String roomCode);
}