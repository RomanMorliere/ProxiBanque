package com.example.proxibanque_romanmorliere.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @OneToOne(cascade = CascadeType.ALL)
    private CompteCourant compteCourant;

    @OneToOne(cascade = CascadeType.ALL)
    private CompteEpargne compteEpargne;

    public double getTotalSolde() {
        double total = 0;
        if (compteCourant != null) total += compteCourant.getSolde();
        if (compteEpargne != null) total += compteEpargne.getSolde();
        return total;
    }
}
