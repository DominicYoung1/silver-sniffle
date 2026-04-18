package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    
    @DeleteMapping("/entries/{id}")
    public void deleteEntry(@PathVariable Long id){
        entryService.deleteEntry(id);
    }

    @PutMapping("/entries/{id}")
    public Entry updateEntry(@PathVariable Long id, @RequestBody Entry entity) {
        
        return entryService.updateEntry(id, entity);
    }
}
