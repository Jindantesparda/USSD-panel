package com.ussd.admin.controller;

import com.ussd.admin.model.UssdCode;
import com.ussd.admin.service.UssdCodeSyncService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ussd-codes")
public class UssdCodeController {

    private final UssdCodeSyncService service;

    public UssdCodeController(UssdCodeSyncService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UssdCode> createCode(@RequestBody UssdCode code) {
        return ResponseEntity.ok(service.saveToAll(code));
    }

    @GetMapping
    public List<UssdCode> getAllCodes() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCode(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}
