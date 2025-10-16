package ar.utnfrc.tpi.catalogos.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Camion {
    @Id
    @GeneratedValue
    private UUID id;
    private String dominio;
    private double capPeso;
    private double capVolumen;
    private double costoKm;
    private double consumoProm;
    private boolean disponible = true;

    // getters/setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getDominio() { return dominio; }
    public void setDominio(String dominio) { this.dominio = dominio; }
    public double getCapPeso() { return capPeso; }
    public void setCapPeso(double capPeso) { this.capPeso = capPeso; }
    public double getCapVolumen() { return capVolumen; }
    public void setCapVolumen(double capVolumen) { this.capVolumen = capVolumen; }
    public double getCostoKm() { return costoKm; }
    public void setCostoKm(double costoKm) { this.costoKm = costoKm; }
    public double getConsumoProm() { return consumoProm; }
    public void setConsumoProm(double consumoProm) { this.consumoProm = consumoProm; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
