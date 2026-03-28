package com.dominicyoung.journal;

import javax.swing.text.html.parser.Entity;

import org.springframework.data.jpa.repository.JpaRepository;

//This file will serve as the springboot and database repo file for the Entry class.
public interface EntryRepository extends JpaRepository<Entry, Long> {
    
}
