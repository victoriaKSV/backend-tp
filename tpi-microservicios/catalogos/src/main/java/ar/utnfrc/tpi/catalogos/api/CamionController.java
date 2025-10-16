package ar.utnfrc.tpi.catalogos.api;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import ar.utnfrc.tpi.catalogos.repo.CamionRepo;
import ar.utnfrc.tpi.catalogos.domain.Camion;

@RestController
@RequestMapping("/api/camiones")
public class CamionController {
    private final CamionRepo repo;
    public CamionController(CamionRepo repo){ this.repo = repo; }

    @GetMapping
    public List<Camion> list(){ return repo.findAll(); }

    @GetMapping("/libres")
    public List<Camion> libres(){ return repo.findByDisponibleTrue(); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    @PreAuthorize("hasRole('admin')")
    public Camion create(@RequestBody Camion c){ return repo.save(c); }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('admin')")
    public Camion patch(@PathVariable UUID id, @RequestBody Camion in){
        Camion c = repo.findById(id).orElseThrow();
        if(in.getDominio()!=null) c.setDominio(in.getDominio());
        c.setCapPeso(in.getCapPeso()!=0? in.getCapPeso(): c.getCapPeso());
        c.setCapVolumen(in.getCapVolumen()!=0? in.getCapVolumen(): c.getCapVolumen());
        c.setCostoKm(in.getCostoKm()!=0? in.getCostoKm(): c.getCostoKm());
        c.setConsumoProm(in.getConsumoProm()!=0? in.getConsumoProm(): c.getConsumoProm());
        c.setDisponible(in.isDisponible());
        return repo.save(c);
    }
}
