package com.workintech.s18d1.util;

import com.workintech.s18d1.entity.Burger;
import com.workintech.s18d1.exceptions.BurgerErrorException;
import org.springframework.http.HttpStatus;

public class BurgerValidation {

    public static void validateBurgerName(Burger burger) {

        if (burger == null) {
            throw new BurgerErrorException("Burger boş olamaz", HttpStatus.BAD_REQUEST);
        }

        if (burger.getName() == null || burger.getName().isBlank()) {
            throw new BurgerErrorException("Burger adı boş olamaz", HttpStatus.BAD_REQUEST);
        }

        if (burger.getPrice() == null || burger.getPrice() <= 0) {
            throw new BurgerErrorException(
                    "Burger fiyatı 0'dan büyük olmalıdır",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (burger.getBreadType() == null) {
            throw new BurgerErrorException("Bread type boş olamaz", HttpStatus.BAD_REQUEST);
        }

        if (burger.getContents() == null || burger.getContents().isBlank()) {
            throw new BurgerErrorException("Burger içeriği boş olamaz", HttpStatus.BAD_REQUEST);
        }
    }
}