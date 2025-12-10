package com.parametros.extremos.tourismadmin.controller;

import com.parametros.extremos.tourismadmin.dto.ContactDto;
import com.parametros.extremos.tourismadmin.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public ResponseEntity<com.parametros.extremos.tourismadmin.model.Contact> createContact(@RequestBody com.parametros.extremos.tourismadmin.model.Contact contact) {
        com.parametros.extremos.tourismadmin.model.Contact createdContact = contactService.createContact(contact);
        return ResponseEntity.ok(createdContact);
    }

    @GetMapping
    public ResponseEntity<List<com.parametros.extremos.tourismadmin.model.Contact>> getAllContacts() {
        List<com.parametros.extremos.tourismadmin.model.Contact> contacts = contactService.getAllContacts();
        return ResponseEntity.ok(contacts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<com.parametros.extremos.tourismadmin.model.Contact> getContactById(@PathVariable Long id) {
        java.util.Optional<com.parametros.extremos.tourismadmin.model.Contact> contactOpt = contactService.getContactById(id);
        return contactOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
        return ResponseEntity.noContent().build();
    }
}