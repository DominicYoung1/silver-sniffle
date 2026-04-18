package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.Id;

import java.util.*;

//This service serves as the home for the buiz logic between the controller and the repo.
@Service
public class EntryService {
    
    @Autowired
    EntryRepository entryRepository;

    public List<Entry> getAllEntries() {
        List<Entry> listOfEntries = entryRepository.findAll();
        return listOfEntries;
    }
    
    public Entry postCreateEntry( Entry entry) {
        entry.setDateAndTime();
        return entryRepository.save(entry);
    }

    public void deleteEntry(Long id){
        entryRepository.deleteById(id);
    }

    public Entry updateEntry(Long id, Entry updatedEntry){
        Optional<Entry> existingEntry = entryRepository.findById(id);
        if (existingEntry.isPresent()){
            Entry oGEntry = existingEntry.get();
            oGEntry.content = updatedEntry.content;
            entryRepository.save(oGEntry);
            return oGEntry;
        }  
        throw new RuntimeException("Entry not found.");      
    }
}
