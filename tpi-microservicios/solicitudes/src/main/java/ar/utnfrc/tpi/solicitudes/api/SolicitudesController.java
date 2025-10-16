package ar.utnfrc.tpi.solicitudes.api;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

import ar.utnfrc.tpi.solicitudes.repo.SolicitudRepo;
import ar.utnfrc.tpi.solicitudes.domain.Solicitud;

@RestController
@RequestMapping("/api/solicitudes")
public class SolicitudesController {
    private final SolicitudRepo repo;
    private final DistanciasClient dist;

    public SolicitudesController(SolicitudRepo repo, DistanciasClient dist){
        this.repo = repo; this.dist = dist;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('admin','cliente')")
    public List<Solicitud> list(){ return repo.findAll(); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    @PreAuthorize("hasAnyRole('admin','cliente')")
    public Solicitud crear(@RequestBody Solicitud s){
        Map<String,Object> r = dist.calcular(s.getOrigenLat(), s.getOrigenLon(), s.getDestinoLat(), s.getDestinoLon());
        double km = ((Number) r.get("km")).doubleValue();
        double durHoras = ((Number) r.get("duracionHoras")).doubleValue();
        // cálculo simple de costo estimado: 1000 por tramo + 120 ARS/km
        double costo = 1000 + km * 120;
        s.setTiempoEstimadoHoras(durHoras);
        s.setCostoEstimado(costo);
        s.setEstado("programada");
        return repo.save(s);
    }
}
