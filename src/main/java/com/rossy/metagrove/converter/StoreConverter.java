package com.rossy.metagrove.converter;

import com.rossy.metagrove.controller.api.dto.game.out.GameDtoOutStore;
import com.rossy.metagrove.domain.Store;
import com.rossy.metagrove.service.StoreService;

public class StoreConverter {

        public GameDtoOutStore convertToDto(Store store) {
            // Store store = storeService.getStore(gameStore.getStore().getId());
            GameDtoOutStore storeDto = new GameDtoOutStore(store.getId(), store.getName(), store.getIsLibraryOnline(), store.getLinkToLibrary());
            return storeDto;
        }
}
