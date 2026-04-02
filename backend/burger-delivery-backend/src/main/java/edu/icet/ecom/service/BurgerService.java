package edu.icet.ecom.service;

import edu.icet.ecom.entity.Burger;
import edu.icet.ecom.repository.BurgerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BurgerService {

    @Autowired
    private BurgerRepository burgerRepository;

    public List<Burger> getAllBurgers() {
        return burgerRepository.findAll();
    }

    public Optional<Burger> getBurgerById(Long id) {
        return burgerRepository.findById(id);
    }

    public Burger createBurger(Burger burger) {
        return burgerRepository.save(burger);
    }

    public Burger updateBurger(Long id, Burger burgerDetails) {
        Burger burger = burgerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Burger not found"));
        burger.setName(burgerDetails.getName());
        burger.setDescription(burgerDetails.getDescription());
        burger.setBasePrice(burgerDetails.getBasePrice());
        burger.setImageUrl(burgerDetails.getImageUrl());
        return burgerRepository.save(burger);
    }

    public void deleteBurger(Long id) {
        burgerRepository.deleteById(id);
    }
}