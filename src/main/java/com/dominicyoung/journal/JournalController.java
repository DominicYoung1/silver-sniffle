package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class JournalController {
    @Autowired
    JournalService journalService;

    @GetMapping("/journals")
    public List<Journal> getAllJournals() {
        return journalService.getAllJournals();
    }
    @PostMapping("/journals")
    public Journal postCreateJournal(@RequestBody Journal journal) {
        //TODO: process POST request
        
        return journalService.postCreateJournal(journal);
    }
    @DeleteMapping("/journals/{id}")
    public void deleteJournal(@PathVariable Long id){
        journalService.deleteJournal(id);
    }

    @PutMapping("/journals/{id}")
    public Journal updateJournal(@PathVariable Long id, @RequestBody Journal entity){
        return journalService.updateJournal(id, entity);
    }
    
    
}
