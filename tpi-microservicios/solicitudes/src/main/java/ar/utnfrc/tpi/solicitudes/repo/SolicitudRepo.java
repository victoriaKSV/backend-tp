package ar.utnfrc.tpi.solicitudes.repo;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ar.utnfrc.tpi.solicitudes.domain.Solicitud;

public interface SolicitudRepo extends JpaRepository<Solicitud, UUID> { }
