package com.rossy.metagrove.config;

import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

import com.rossy.metagrove.converter.DeveloperConverter;
import com.rossy.metagrove.converter.GameConverter;
import com.rossy.metagrove.converter.StoreConverter;
import com.rossy.metagrove.converter.UserGameStoreConverter;
import com.rossy.metagrove.service.StoreService;

@Configuration
@EnableAsync
@EnableCaching
public class AppConfig {
    private final StoreService storeService;

    public AppConfig(StoreService storeService) {
        this.storeService = storeService;
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public GameConverter gameConverter() {
        return new GameConverter(storeService);
    }

    @Bean
    public StoreConverter storeConverter() {
        return new StoreConverter();
    }

    @Bean
    public DeveloperConverter developerConverter() {
        return new DeveloperConverter();
    }

    @Bean
    public UserGameStoreConverter userGameStoreConverter() {
        return new UserGameStoreConverter();
    }
}
