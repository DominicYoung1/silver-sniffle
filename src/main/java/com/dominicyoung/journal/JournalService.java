package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class JournalService {
    
    @Autowired
    JournalRepository journalRepository;

    public List<Journal> getAllJournals(){
        List<Journal> listOfJournals = journalRepository.findAll();
        return listOfJournals;
    }
    public Journal postCreateJournal(Journal journal){
        return journalRepository.save(journal);
    }
}
