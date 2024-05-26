package com.rossy.metagrove.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity(name="Game")
@Table(name="game")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    @NotBlank(message = "Game title cannnot be blank")
    private String title;

    @Column
    private String description;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    // @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "developer_id")
    private Developer developer;

    @OneToMany(mappedBy = "game")
    private List<GameStore> stores;

    public Game() {
    }

    public Game(String title, Developer developer) {
        this.title = title;
        this.developer = developer;
    }

    public Game(String title, String description, Developer developer) {
        this.title = title;
        this.description = description;
        this.developer = developer;
    }

    public Game(String title, String description, Developer developer, List<GameStore> stores) {
        this.title = title;
        this.description = description;
        this.developer = developer;
        this.stores = stores;
    }

    public Game(long id, String title, String description, Developer developer, List<GameStore> stores) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.developer = developer;
        this.stores = stores;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Developer getDeveloper() {
        return developer;
    }

    public void setDeveloper(Developer developer) {
        this.developer = developer;
    }

    public List<GameStore> getStores() {
        return stores;
    }

    public void setStores(List<GameStore> stores) {
        this.stores = stores;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", developerId=" + developer.getId() +
                ", stores.size=" + stores.size() +
                '}';
    }
}
