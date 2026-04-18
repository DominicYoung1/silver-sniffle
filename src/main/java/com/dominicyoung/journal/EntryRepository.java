package com.dominicyoung.journal;
import java.util.*;


import org.springframework.data.jpa.repository.JpaRepository;

//This file will serve as the springboot and database repo file for the Entry class.
public interface EntryRepository extends JpaRepository<Entry, Long> {
    List<Entry> findAllByAuthor_Id(Long authorId);
    List<Entry> findAllByJournal_Id(Long journalId);
}
