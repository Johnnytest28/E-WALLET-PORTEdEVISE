package com.groupe24.contoler;

import com.groupe24.model.*;
import com.groupe24.service.PorteFeuilleService;
import org.springframework.web.bind.annotation.*;
import com.groupe24.model.Transaction;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/portefeuilles")
public class PorteFeuilleController {
    private final PorteFeuilleService service;

    public PorteFeuilleController(PorteFeuilleService service) {
        this.service = service;
    }

    @PostMapping
    public PorteFeuille creer(@RequestParam Devise devise) {
        return service.creer(devise);
    }

    @GetMapping("/{id}")
    public PorteFeuille trouver(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping("/{id}/depot")
    public PorteFeuille deposer(@PathVariable Long id, @RequestParam BigDecimal montant , @RequestParam MoyenRecharge moyen) {
        return service.deposer(id,montant,moyen);
    }

    @PostMapping("/{id}/retrait")
    public PorteFeuille retrait(@PathVariable Long id,@RequestParam BigDecimal montant) {
        return service.retirer(id,montant);
    }

    @GetMapping("/{id}/historique")
    public List<Transaction> historique(@PathVariable Long id){
        return service.historique(id);
    }
}
