package com.rossy.metagrove.converter;

import com.rossy.metagrove.controller.api.dto.StoreDto;
import com.rossy.metagrove.domain.Store;
import com.rossy.metagrove.service.StoreService;

public class StoreConverter {
        

        public StoreDto convertToDto(Store store) {
            // Store store = storeService.getStore(gameStore.getStore().getId());
            StoreDto storeDto = new StoreDto(store.getId(), store.getName(), store.getIsLibraryOnline(), store.getLinkToLibrary());
            return storeDto;
        }
}
