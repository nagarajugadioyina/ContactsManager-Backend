package com.example.controller;
import com.example.repository.ContactRepo;

import com.example.entity.Contact;

import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/contacts")
@CrossOrigin(origins="https://contactsmanager-frontend.vercel.app")
public class ContactController {

    private final ContactRepo repository;

    public ContactController(ContactRepo repository) {
        this.repository = repository;
    }

    // Health check
    @GetMapping("/")
    public String home() {
        return "Contacts API is running";
    }

    // List all contacts
    @GetMapping
    public List<Contact> list() {
        return repository.findAll(Sort.by("name"));
    }
    @GetMapping("/{id}")
    public Contact getById(@PathVariable Long id) {
    	return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Contact add(@Valid @RequestBody Contact contact) {
        contact.setId(null);
        return repository.save(contact);
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @Valid @RequestBody Contact contact) {
        Contact existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));
        existing.setName(contact.getName());
        existing.setPhone(contact.getPhone());
        existing.setEmail(contact.getEmail());
        return repository.save(existing);
    }
    
    @PatchMapping("/{id}")
    public Contact patchCon(@PathVariable Long id, @Valid @RequestBody Contact contact) {
    	Contact existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));
    	  if(existing!=null) {
    		  if(contact.getName()!=null) {
    			  existing.setName(contact.getName());
    		  }
    		  if(contact.getPhone()!=null) {
    			  existing.setPhone(contact.getPhone());
    		  }
    		  if(contact.getEmail()!=null) {
    			  existing.setEmail(contact.getEmail());
    		  }
    		  return repository.save(existing);
    	  }
    	  return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}