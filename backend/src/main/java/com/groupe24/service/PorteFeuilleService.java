package com.groupe24.service;

import com.groupe24.model.Devise;
import com.groupe24.model.PorteFeuille;
import com.groupe24.repository.PorteFeuilleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class PorteFeuilleService {

    private final PorteFeuilleRepository repository;
    public PorteFeuilleService(PorteFeuilleRepository repository) {
        this.repository = repository;
    }

    public PorteFeuille creer(Devise devise) {
        return repository.save(new PorteFeuille(devise));
    }

    public PorteFeuille trouver(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("PORTE FEUILLE INTROUVABLE !!"));
    }

    public PorteFeuille deposer(Long id , BigDecimal montant){
        PorteFeuille porteFeuille = trouver(id);
        porteFeuille.crediter(montant);
        return porteFeuille;
    }

    public PorteFeuille retirer(Long id , BigDecimal montant){
        PorteFeuille porteFeuille = trouver(id);
        porteFeuille.debiter(montant);
        return porteFeuille;
    }
}
