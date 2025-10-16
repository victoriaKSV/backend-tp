package ar.utnfrc.tpi.catalogos.repo;
import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ar.utnfrc.tpi.catalogos.domain.Camion;

public interface CamionRepo extends JpaRepository<Camion, UUID> {
    List<Camion> findByDisponibleTrue();
}
