package com.rossy.metagrove.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rossy.metagrove.domain.User;

public interface UserRepository extends JpaRepository<User, Long>{
    User findByUsername(String username);
}
