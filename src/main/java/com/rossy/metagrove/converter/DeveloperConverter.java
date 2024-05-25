package com.rossy.metagrove.converter;

import com.rossy.metagrove.controller.api.dto.developer.DeveloperDtoIn;
import com.rossy.metagrove.controller.api.dto.developer.DeveloperDtoOut;
import com.rossy.metagrove.domain.Developer;
import com.rossy.metagrove.domain.Game;

public class DeveloperConverter {
    public DeveloperDtoOut convertToDto(Developer developer) {
        DeveloperDtoOut developerDto = new DeveloperDtoOut();
        developerDto.setId(developer.getId());
        developerDto.setName(developer.getName());
        developerDto.setFounded(developer.getFounded());
        developerDto.setCountry(developer.getCountry().getName());
        return developerDto;
    }

    public DeveloperDtoOut convertToDtoWithGames(Developer developer) {
        DeveloperDtoOut developerDto = new DeveloperDtoOut();
        developerDto.setId(developer.getId());
        developerDto.setName(developer.getName());
        developerDto.setFounded(developer.getFounded());
        developerDto.setCountry(developer.getCountry().getName());
        if (developer.getGames() != null) {
            developerDto.setGameIds(developer.getGames().stream().map(Game::getId).toList());
        }
        return developerDto;
    }

    public Developer convertToEntity(DeveloperDtoIn developerDto) {
        Developer developer = new Developer();
        developer.setId(developerDto.getId());
        developer.setName(developerDto.getName());
        developer.setFounded(developerDto.getFounded());
        developer.setCountry(developerDto.getCountry());
        // developer.setGames(developerDto.getGameIds().stream().map(gameId -> new Game(gameId)).toList());
        return developer;
    }
}
