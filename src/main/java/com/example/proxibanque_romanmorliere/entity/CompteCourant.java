package com.example.proxibanque_romanmorliere.entity;

import jakarta.persistence.Entity;
import lombok.*;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CompteCourant extends Compte {

    private double decouvertAutorise = 1000.0;
}
