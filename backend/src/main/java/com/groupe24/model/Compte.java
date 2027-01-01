package com.groupe24.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
@Entity
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated
    @Column(nullable = false)
    private TypeCompte type;

    @OneToOne(cascade = CascadeType.ALL, optional = false)
    private PorteFeuille portefeuille;

    @JsonIgnore
    @Column(nullable = false)
    private String pin;

    public Compte() {}

    public Compte (String pin, TypeCompte type, Devise devise) {
        this.pin = pin;
        this.type = type;
        this.portefeuille = new PorteFeuille(devise);
    }

    public Long getId() {
        return id;
    }
    public String getPin() {return pin;}
    public TypeCompte getType() {return type;}
    public PorteFeuille getPortefeuille() {return portefeuille;}
}
