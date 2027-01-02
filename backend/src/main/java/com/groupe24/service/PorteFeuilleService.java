package com.groupe24.service;

import com.groupe24.model.Devise;
import com.groupe24.model.PorteFeuille;
import com.groupe24.repository.PorteFeuilleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.groupe24.model.MoyenRecharge;
import com.groupe24.model.Transaction;
import com.groupe24.model.TypeTransaction;
import com.groupe24.repository.TransactionRepository;
import java.util.List;


import java.math.BigDecimal;

@Service
@Transactional
public class PorteFeuilleService {

    private final PorteFeuilleRepository repository;
    private final TransactionRepository transactions;
    public PorteFeuilleService(PorteFeuilleRepository repository, TransactionRepository transactions) {
        this.repository = repository;
        this.transactions = transactions;
    }

    public PorteFeuille creer(Devise devise) {
        return repository.save(new PorteFeuille(devise));
    }

    public PorteFeuille trouver(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("PORTE FEUILLE INTROUVABLE !!"));
    }

    public PorteFeuille deposer(Long id , BigDecimal montant, MoyenRecharge moyen) {
        PorteFeuille porteFeuille = trouver(id);
        porteFeuille.crediter(montant);
        transactions.save(new Transaction(TypeTransaction.DEPOT, montant, porteFeuille.getDevise(),null, porteFeuille, moyen));
        return porteFeuille;
    }

    public PorteFeuille retirer(Long id , BigDecimal montant){
        PorteFeuille porteFeuille = trouver(id);
        porteFeuille.debiter(montant);
        return porteFeuille;
    }

    public List<Transaction> historique(Long id){
        PorteFeuille portefeuille = trouver(id);
        return transactions.findBySourceOrDestinationOrderByDateDesc(portefeuille,portefeuille);
    }
}
