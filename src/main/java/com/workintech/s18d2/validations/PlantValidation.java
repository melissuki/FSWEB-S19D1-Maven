package com.workintech.s18d2.validations;

import com.workintech.s18d2.exceptions.PlantException;
import org.springframework.http.HttpStatus;

public class PlantValidation {
    public static void checkId(Long id) {
        if(id == null || id < 0) {
            throw new PlantException("Id 0dan küçük olamaz: " + id, HttpStatus.BAD_REQUEST);
        }
    }
}
