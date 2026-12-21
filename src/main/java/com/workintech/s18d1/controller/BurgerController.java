package com.workintech.s18d1.controller;

import com.workintech.s18d1.dao.BurgerDao;
import com.workintech.s18d1.entity.Burger;
import com.workintech.s18d1.entity.BreadType;
import com.workintech.s18d1.exceptions.BurgerErrorException;
import com.workintech.s18d1.util.BurgerValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/workintech/burgers")
public class BurgerController {
    private final BurgerDao burgerDao;
    private final BurgerValidation burgerValidation;

    public BurgerController(BurgerDao burgerDao, BurgerValidation burgerValidation) {
        this.burgerDao = burgerDao;
        this.burgerValidation = burgerValidation;
    }

    // Tüm burgerleri getir
    @GetMapping
    public List<Burger> findAll() {
        return burgerDao.findAll();
    }

    @GetMapping("/{id}")
    public Burger findById(@PathVariable Integer id) {
        Burger burger = burgerDao.findById(id);

        if (burger == null) {
            throw new BurgerErrorException(
                    "Burger bulunamadı! ID: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        return burger;
    }

    @PostMapping
    public Burger save(@RequestBody Burger burger) {
        burgerValidation.validateBurger(burger);
        return burgerDao.save(burger);
    }

    @PutMapping("/{id}")
    public Burger update(@PathVariable Integer id, @RequestBody Burger burger) {
        Burger existingBurger = burgerDao.findById(id);

        if (existingBurger == null) {
            throw new BurgerErrorException(
                    "Burger bulunamadı! ID: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        burger.setId(id);
        burgerValidation.validateBurger(burger);

        return burgerDao.update(burger);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Integer id) {
        Burger burger = burgerDao.findById(id);

        if (burger == null) {
            throw new BurgerErrorException(
                    "Burger bulunamadı! ID: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        burgerDao.remove(id);
    }

    // Fiyata göre burgerleri getir
    @GetMapping("/findByPrice")
    public List<Burger> findByPrice(@RequestBody Double price) {
        return burgerDao.findByPrice(price);
    }

    // Ekmek türüne göre burgerleri getir
    @GetMapping("/findByBreadType")
    public List<Burger> findByBreadType(@RequestBody BreadType breadType) {
        return burgerDao.findByBreadType(breadType);
    }

    // İçeriğe göre burgerleri getir
    @GetMapping("/findByContent")
    public List<Burger> findByContent(@RequestBody String content) {
        return burgerDao.findByContent(content);
    }
}