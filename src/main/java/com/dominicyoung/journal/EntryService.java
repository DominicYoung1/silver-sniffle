package com.dominicyoung.journal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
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
}
