package com.groupe24.contoler;


import com.groupe24.model.Compte;
import com.groupe24.model.Devise;
import com.groupe24.model.TypeCompte;
import com.groupe24.service.CompteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comptes")
public class CompteController {
    private final CompteService service;
    public CompteController(CompteService service) {
        this.service = service;
    }

    record NouveauCompte(String pin , TypeCompte type, Devise devise) {}

    @PostMapping
    public Compte creer(@RequestBody NouveauCompte demande) {
        return service.creer(demande.pin(), demande.type(), demande.devise(  ));
    }
}
