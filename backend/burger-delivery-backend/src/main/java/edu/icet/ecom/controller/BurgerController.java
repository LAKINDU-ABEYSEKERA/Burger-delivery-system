package edu.icet.ecom.controller;

import edu.icet.ecom.entity.Burger;
import edu.icet.ecom.service.BurgerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/burgers")
@CrossOrigin(origins = "*")
public class BurgerController {

    @Autowired
    private BurgerService burgerService;

    @GetMapping
    public List<Burger> getAllBurgers() {
        return burgerService.getAllBurgers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Burger> getBurgerById(@PathVariable Long id) {
        return burgerService.getBurgerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Burger> createBurger(@Valid @RequestBody Burger burger) {
        Burger created = burgerService.createBurger(burger);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Burger> updateBurger(@PathVariable Long id, @Valid @RequestBody Burger burger) {
        try {
            Burger updated = burgerService.updateBurger(id, burger);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBurger(@PathVariable Long id) {
        burgerService.deleteBurger(id);
        return ResponseEntity.noContent().build();
    }
}