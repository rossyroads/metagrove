package com.rossy.metagrove.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.rossy.metagrove.controller.api.dto.game.in.GameDtoIn;
import com.rossy.metagrove.domain.Country;
import com.rossy.metagrove.domain.Developer;
import com.rossy.metagrove.domain.Game;
import com.rossy.metagrove.repository.DeveloperRepository;
import com.rossy.metagrove.repository.GameRepository;


@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class GameServiceUnitTest {
    @MockBean
    private GameRepository gameRepository;
    // @Autowired
    // private DeveloperRepository developerRepository;
    @MockBean
    private DeveloperRepository developerMockRepository;
    @Autowired
    private GameService gameService;

    private long gameIdNonExistent = 9999L;
    // private int gameCount = 5;
    // private long userId = 9999L;

    private Developer createdDeveloper;

    // @BeforeAll
    // public void setupAll() {
    //     createdDeveloper = developerRepository.save(new Developer("Developer 1", LocalDate.now(), Country.BRAZIL));
    // }
    
    // @AfterAll
    // public void tearDownAll() {
    //     developerRepository.delete(createdDeveloper);
    // }

    @Test
    void updateGameFailsWhenGameDoesntExist() {
        // Arrange
        given(gameRepository.findById(gameIdNonExistent)).willReturn(Optional.empty());

        // Act
        var updateSucceeded = gameService.updateGame(
            gameIdNonExistent, new GameDtoIn("Title", "New description", 1));

        // Assert
        assertNull(updateSucceeded);
        verify(gameRepository, never()).save(any());
    }

    @Test
    void updateGameSuccessWhenGameExists() {
        // Arrange
        var developer = new Developer("Developer 2", LocalDate.now(), Country.BRAZIL);
        var game = new Game("My Game", "It's mine", developer);
        game.setId(gameIdNonExistent);
        // given(developerMockRepository.findById(developer.getId())).willReturn(Optional.of(developer));
        given(gameRepository.getGameFetched(gameIdNonExistent)).willReturn(Optional.of(game));

        // Act
        var updateSucceeded = gameService.updateGame(gameIdNonExistent, new GameDtoIn("My Game", "funny description", developer.getId()));

        // Assert
        assertNotNull(updateSucceeded);
        ArgumentCaptor<Game> gameCaptor = ArgumentCaptor.forClass(Game.class);
        verify(gameRepository).save(gameCaptor.capture());
        assertEquals("funny description", gameCaptor.getValue().getDescription());
    }
}
