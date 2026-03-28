package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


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
    
    
}
