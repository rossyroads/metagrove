package com.rossy.metagrove.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rossy.metagrove.domain.GameStore;

@Repository
public interface GameStoreRepository extends JpaRepository<GameStore, Long>{
    Optional<GameStore> findByGameIdAndStoreId(long gameId, long storeId);

}
