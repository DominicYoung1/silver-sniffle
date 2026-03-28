package com.dominicyoung.journal;

import org.springframework.data.jpa.repository.JpaRepository;

//This file is the springboot and database repo file for the Journal class.
public interface JournalRepository extends JpaRepository<Journal, Long> {
    
}
