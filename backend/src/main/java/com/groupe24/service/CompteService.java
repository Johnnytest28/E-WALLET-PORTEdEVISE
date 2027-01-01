package com.groupe24.service;

import com.groupe24.model.Compte;
import com.groupe24.model.Devise;
import com.groupe24.model.TypeCompte;
import com.groupe24.repository.CompteRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CompteService {
    private final CompteRepository repository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public CompteService(CompteRepository repository) {
        this.repository = repository;
    }

    public Compte creer(String pin, TypeCompte type, Devise devise) {
        if ( pin == null || !pin.matches("[0-9]{5}") ) {
            throw new IllegalArgumentException("LE CODE PIN DOIT ÊTRE CONSTITUE DE 5 CHIFFRES");
        }
        String pinBrouille = encoder.encode( pin );
        return repository.save(new Compte(pinBrouille,type,devise));
    }
}
