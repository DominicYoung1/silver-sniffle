package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class EntryController {
    
    @Autowired
    EntryRepository entryRepository;

    @GetMapping("/entries")
    public List<Entry> getAllEntries() {

        List<Entry> listOfEntries = entryRepository.findAll();
        return listOfEntries;
    }
    
    @PostMapping("/entries")
    public Entry postCreateEntry(@RequestBody Entry entry) {
        //TODO: process POST request

        return entryRepository.save(entry);
    }
    
}
