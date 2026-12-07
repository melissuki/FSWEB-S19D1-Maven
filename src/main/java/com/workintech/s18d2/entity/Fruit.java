package com.workintech.s18d2.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="fruit", schema="fsweb")
public class Fruit {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @NotBlank(message="Name boş olamaz")
    @Column(name="name")
    private String name;

    @NotNull(message="Price boş olamaz")
    @Positive(message="Price sıfırdan büyük olmalı")
    @Column(name="price")
    private Double price;

    @NotNull(message="FruitType boş olamaz")
    @Enumerated(EnumType.STRING)
    @Column(name="fruit_type")
    private FruitType fruitType;
}
