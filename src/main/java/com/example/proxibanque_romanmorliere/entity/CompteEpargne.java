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
public class CompteEpargne extends Compte {

    private double tauxRemuneration = 0.03;
}
