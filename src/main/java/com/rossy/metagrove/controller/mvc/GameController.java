package com.rossy.metagrove.controller.mvc;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.rossy.metagrove.controller.mvc.viewmodel.DeveloperViewModel;
import com.rossy.metagrove.controller.mvc.viewmodel.GameViewModel;
import com.rossy.metagrove.domain.Game;
// import com.rossy.metagrove.domain.Store;
import com.rossy.metagrove.service.DeveloperService;
import com.rossy.metagrove.service.GameService;
import com.rossy.metagrove.service.StoreService;

import jakarta.validation.Valid;

// import java.util.*;

@Controller
@RequestMapping("/games")
public class GameController {
    private final GameService gameService;
    private final StoreService storeService;
    private final DeveloperService developerService;

    // @Autowired
    public GameController(GameService gameService, StoreService storeService, DeveloperService developerService) {
        this.gameService = gameService;
        this.storeService = storeService;
        this.developerService = developerService;
    }

    @GetMapping
    public ModelAndView showGames(){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("game/index");
        modelAndView.addObject("games", 
            gameService.getGames()
                .stream()
                .map(game -> new GameViewModel(game.getId(), game.getTitle(), game.getDescription(), new DeveloperViewModel(game.getDeveloper().getId(),game.getDeveloper().getName(),game.getDeveloper().getFounded(),game.getDeveloper().getCountry().getName())))
                // , game.getStores().stream().map(gameStore -> gameStore.getId()).toList()
                .toList()
        );
        modelAndView.addObject("developers", 
            developerService.getDevelopers()
                .stream()
                .map(developer -> new DeveloperViewModel(developer.getId(), developer.getName(), developer.getFounded(), developer.getCountry().getName()))
                .toList()
        );
        return modelAndView;
    }

    @GetMapping("/{id}")
    // public String showGame(Model model, @PathVariable(value = "id") Long id){
    public String showGame(){
        // model.addAttribute("game",gameService.getGame(id));
        return "game/game";
    }

    // @GetMapping("/add")
    // public String showAddGame(Model model){
    //     Game game = new Game();
    //     model.addAttribute("addGameForm", game);
    //     return "game/add";
    // }

    @PostMapping("/register")
    public String registerNewGame(@Valid @ModelAttribute Game game, BindingResult errors, Model model){
        model.addAttribute("addGameForm", new Game());
        if (errors.hasErrors()) {
            model.addAttribute("message2", errors.getAllErrors().stream().findFirst().orElse(null).getDefaultMessage());
            return "game/add";
        }
        gameService.addGame(game);
        model.addAttribute("message", "Successfully added");
        return "game/add";
    }

}
