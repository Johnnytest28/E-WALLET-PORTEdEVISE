package com.groupe24.repository;

import com.groupe24.model.PorteFeuille;
import com.groupe24.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findBySourceOrDestinationOrderByDateDesc(PorteFeuille source, PorteFeuille destination);
}
