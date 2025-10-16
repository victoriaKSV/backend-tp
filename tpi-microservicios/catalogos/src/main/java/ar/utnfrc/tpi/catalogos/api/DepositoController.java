package ar.utnfrc.tpi.catalogos.api;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import ar.utnfrc.tpi.catalogos.repo.DepositoRepo;
import ar.utnfrc.tpi.catalogos.domain.Deposito;

@RestController
@RequestMapping("/api/depositos")
public class DepositoController {
    private final DepositoRepo repo;
    public DepositoController(DepositoRepo repo){ this.repo = repo; }

    @GetMapping
    public List<Deposito> list(){ return repo.findAll(); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public Deposito create(@RequestBody Deposito d){ return repo.save(d); }
}
