package com.groupe14.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class PorteFeuille {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal solde = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Devise devise;

    protected PorteFeuille() {

    }

    public PorteFeuille(Devise devise) {
        this.devise = devise;
    }
    public long getId() {
        return id;
    }
    public BigDecimal getSolde() {
        return solde;
    }
    public Devise getDevise() {
        return devise;
    }

    public void crediter(BigDecimal montant){
        if (montant.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("MONTANT INVALID");
        }
        solde = solde.add(montant);
    }

    public void debiter(BigDecimal montant){
        if (montant.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("MONTANT INVALID");
        } else if (montant.compareTo(solde) > 0 ) {
            throw new IllegalArgumentException("SOLDE INSUFFISANT");
        }
        solde = solde.subtract(montant);
    }

}
