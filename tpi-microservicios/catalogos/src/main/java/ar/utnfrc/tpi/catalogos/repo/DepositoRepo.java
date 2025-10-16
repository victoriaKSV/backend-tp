package ar.utnfrc.tpi.catalogos.repo;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ar.utnfrc.tpi.catalogos.domain.Deposito;

public interface DepositoRepo extends JpaRepository<Deposito, UUID> { }
