package com.rossy.metagrove.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rossy.metagrove.domain.Developer;

import java.util.List;

@Repository
public interface DeveloperRepository extends JpaRepository<Developer,Long> {
    Developer getDeveloperById(Long id);

    @Query("SELECT d FROM Developer d")
    List<Developer> getDevelopers();

    @Query("SELECT d FROM Developer d LEFT OUTER JOIN FETCH d.games")
    List<Developer> getDevelopersFetched();

    @Query("SELECT d FROM Developer d LEFT OUTER JOIN FETCH d.games WHERE lower(d.name) LIKE :searchTerm1")
    List<Developer> getDevelopersByNameLike(
        String searchTerm1);
}
