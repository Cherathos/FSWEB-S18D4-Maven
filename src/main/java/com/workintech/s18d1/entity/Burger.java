package com.workintech.s18d1.entity;
import com.workintech.s18d1.entity.BreadType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "burgers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Burger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private Double price;

    private boolean isVegan;

    @Enumerated(EnumType.STRING)
    private BreadType breadType;

    private String contents;

    public void setIsVegan(boolean isVegan) {
        this.isVegan = isVegan;
    }

    public boolean getIsVegan() {
        return isVegan;
    }
}