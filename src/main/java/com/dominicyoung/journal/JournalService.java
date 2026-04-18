package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class JournalService {
    
    @Autowired
    JournalRepository journalRepository;
    @Autowired
    EntryRepository entryRepository;

    public List<Journal> getAllJournals(){
        List<Journal> listOfJournals = journalRepository.findAll();
        return listOfJournals;
    }
    public Journal postCreateJournal(Journal journal){
        return journalRepository.save(journal);
    }
    public void deleteJournal(Long id){
        List<Entry> entries = entryRepository.findAllByJournal_Id(id);
        entryRepository.deleteAll(entries);
        journalRepository.deleteById(id);
    }
}
