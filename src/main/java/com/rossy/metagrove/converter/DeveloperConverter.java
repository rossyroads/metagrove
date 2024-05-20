package com.rossy.metagrove.converter;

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
        developerDto.setGameIds(developer.getGames().stream().map(Game::getId).toList());
        return developerDto;
    }
}
