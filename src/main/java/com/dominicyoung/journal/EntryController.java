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
    EntryService entryService;


    @GetMapping("/entries")
    public List<Entry> getAllEntries() {

        return entryService.getAllEntries();
    }
    
    @PostMapping("/entries")
    public Entry postCreateEntry(@RequestBody Entry entry) {
        //TODO: process POST request

        return entryService.postCreateEntry(entry);
    }
    
}
