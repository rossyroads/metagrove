package com.rossy.metagrove.repositories;

import com.rossy.metagrove.domain.Game;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GameRepository {
    public List<Game> readGames(){
        return DataFactory.getGames();
    }
}
