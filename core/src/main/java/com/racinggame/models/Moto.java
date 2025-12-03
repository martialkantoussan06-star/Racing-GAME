package com.racinggame.models;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Moto extends Vehicule {

    private double stabilite;

    public void wheeling() {
    }

    @Override
    public void freestyle() {
    }
}
