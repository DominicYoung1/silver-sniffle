package com.dominicyoung.journal;

import org.springframework.data.jpa.repository.JpaRepository;

/*This file is the repo file for springboot and the database for the User class.
    This should be able to do basic database methods without to much hassle */
public interface UserRepository extends JpaRepository<User, Long> {
    User findByPenName(String penName);
}
