package com.rossy.metagrove.converter;

import com.rossy.metagrove.controller.api.dto.usergamestore.out.UserGameDtoOutGameStore;
import com.rossy.metagrove.controller.api.dto.usergamestore.out.UserGameStoreDtoOut;
import com.rossy.metagrove.domain.GameStore;
import com.rossy.metagrove.domain.UserGameStore;

public class UserGameStoreConverter {
    public UserGameStoreDtoOut convertToDto(UserGameStore userGameStore){
        UserGameStoreDtoOut userGameStoreDtoOut = new UserGameStoreDtoOut();
        userGameStoreDtoOut.setId(userGameStore.getId());
        userGameStoreDtoOut.setUserId(userGameStore.getUser().getId());
        userGameStoreDtoOut.setGameStore(convertGameStoreToDto(userGameStore.getGameStore()));
        userGameStoreDtoOut.setOwned(userGameStore.isOwned());
        userGameStoreDtoOut.setOwnedSetDate(userGameStore.getOwnedSetDate());
        return userGameStoreDtoOut;
    }

    public UserGameDtoOutGameStore convertGameStoreToDto(GameStore gameStore){
        return new UserGameDtoOutGameStore(gameStore.getId(), gameStore.getGame().getId(), gameStore.getStore().getId());
    }
}
