package com.rossy.metagrove.controller.mvc;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.rossy.metagrove.controller.mvc.viewmodel.DeveloperViewModel;
import com.rossy.metagrove.controller.mvc.viewmodel.GameViewModel;
import com.rossy.metagrove.controller.mvc.viewmodel.StoreViewModel;
import com.rossy.metagrove.domain.Store;
import com.rossy.metagrove.security.AdminOnly;
import com.rossy.metagrove.service.StoreService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/stores")
public class StoreController {
    private final StoreService storeService;

    // @Autowired
    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping
    public String showStores(Model model){
        model.addAttribute("stores",storeService.getStores());
        return "store/index";
    }

    @GetMapping("/{id}")
    public ModelAndView showStore(@PathVariable(value = "id") Long id){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("store/store");
        Store store = storeService.getStore(id);
        modelAndView.addObject("store", new StoreViewModel(store.getId(), store.getName(), store.getIsLibraryOnline(), store.getLinkToLibrary()));
        return modelAndView;
    }

    @GetMapping("/add")
    public String addStore(Model model){
        model.addAttribute("addStoreForm", new Store());
        return "store/add";
    }

    @PostMapping("/register")
    @AdminOnly
    public String registerStore(@Valid @ModelAttribute Store store, BindingResult errors, Model model){
        model.addAttribute("addStoreForm", new Store());
        if (errors.hasErrors()) {
            model.addAttribute("message2", errors.getAllErrors().stream().findFirst().orElse(null).getDefaultMessage());
            return "store/add";
        }
        storeService.addStore(store);
        model.addAttribute("message", "Successfully added");
        return "store/add";
    }
}
