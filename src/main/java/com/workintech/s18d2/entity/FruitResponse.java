package com.workintech.s18d2.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FruitResponse {
    private String message;
    private Fruit fruit;
}
