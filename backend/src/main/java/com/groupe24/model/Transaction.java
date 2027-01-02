package com.groupe24.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeTransaction type;

    @Column(nullable = false , precision =  19, scale = 2)
    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Devise devise;

    @Column(nullable = false)
    private LocalDateTime date = LocalDateTime.now();

    @ManyToOne
    @JsonIgnoreProperties ("solde")
    private PorteFeuille source;

    @ManyToOne
    @JsonIgnoreProperties ("solde")
    private PorteFeuille destination;

    @Enumerated(EnumType.STRING)
    private MoyenRecharge moyen;

    protected Transaction() {}

    public Transaction(TypeTransaction type, BigDecimal montant, Devise devise, PorteFeuille source, PorteFeuille destination, MoyenRecharge moyen) {
        this.type = type;
        this.montant = montant;
        this.devise = devise;
        this.source = source;
        this.destination = destination;
        this.moyen = moyen;
    }

    public Long getId() {
        return id;
    }

    public TypeTransaction getType() {
        return type;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public Devise getDevise() {
        return devise;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public PorteFeuille getSource() {
        return source;
    }

    public PorteFeuille getDestination() {
        return destination;
    }

    public MoyenRecharge getMoyen() {
        return moyen;
    }
}
