package com.rossy.metagrove.service;

import org.springframework.stereotype.Service;

import com.rossy.metagrove.domain.GameStore;
import com.rossy.metagrove.repository.GameStoreRepository;

@Service
public class GameStoreService {
    private final GameStoreRepository gameStoreRepository;

    public GameStoreService(GameStoreRepository gameStoreRepository) {
        this.gameStoreRepository = gameStoreRepository;
    }

    public boolean isGameStoreExist(long gameId, long storeId) {
        if (!gameStoreRepository.findByGameIdAndStoreId(gameId, storeId).isPresent()) {
            return false;
        } else {
            return true;
        }
    }

    public GameStore getGameStoreById(long id) {
        return gameStoreRepository.findById(id).orElse(null);
    }
}
