package com.example.ToDo.Controller;
import com.example.ToDo.entity.JournalEntity;
import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController()
@RequestMapping("/journal")
public class JournalEntryController {

        private Map<Long,JournalEntity> journalEnties = new HashMap<>();

        @GetMapping()
        public List<JournalEntity> getAll(){
            return  new ArrayList<>(journalEnties.values());
        }
        @PostMapping()
        public boolean CreateEntry(@RequestBody JournalEntity Entry){
            journalEnties.put(Entry.getId(),Entry);
            return true;
        }
        @GetMapping("id/{id}")
        public JournalEntity getByid(@PathVariable Long id){
            return  journalEnties.get(id);
        }
        @DeleteMapping("id/{id}")
        public JournalEntity deleteEntryByID(@PathVariable Long id)
        {
            JournalEntity Entry = journalEnties.get(id);
            journalEnties.remove(id);
            return Entry;
        }
        @PutMapping("id/{id}")
        public JournalEntity updateEntryById(@PathVariable Long id , @RequestBody JournalEntity Entry){
            journalEnties.put(id,Entry);
            return   journalEnties.get(id);
        }
}
