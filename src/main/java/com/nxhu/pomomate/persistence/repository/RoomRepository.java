package com.nxhu.pomomate.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nxhu.pomomate.persistence.entity.RoomEntity;


@Repository
public interface RoomRepository extends JpaRepository<RoomEntity, Long> {

	Optional<RoomEntity> findByTitle(String title);
}
