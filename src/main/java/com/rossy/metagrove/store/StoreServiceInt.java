package com.rossy.metagrove.store;

import com.rossy.metagrove.game.Game;

import java.util.List;

public interface StoreServiceInt {
    List<Store> getStores();
    Store getStore(Long id);
    void addStore(Store store);
}
