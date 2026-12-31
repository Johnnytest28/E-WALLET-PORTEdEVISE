package com.groupe24.contoler;

import com.groupe24.model.Devise;
import com.groupe24.model.PorteFeuille;
import com.groupe24.service.PorteFeuilleService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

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
    public PorteFeuille deposer(@PathVariable Long id, @RequestParam BigDecimal montant) {
        return service.deposer(id,montant);
    }

    @PostMapping("/{id}/retrait")
    public PorteFeuille retrait(@PathVariable Long id,@RequestParam BigDecimal montant) {
        return service.retirer(id,montant);
    }
}
