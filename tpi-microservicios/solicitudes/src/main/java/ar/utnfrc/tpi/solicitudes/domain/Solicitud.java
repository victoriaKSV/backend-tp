package ar.utnfrc.tpi.solicitudes.domain;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.OffsetDateTime;

@Entity
public class Solicitud {
    @Id @GeneratedValue
    private UUID id;
    private String clienteNombre;
    private String clienteEmail;
    private double origenLat;
    private double origenLon;
    private double destinoLat;
    private double destinoLon;

    private String estado = "borrador";
    private Double costoEstimado;
    private Double tiempoEstimadoHoras;
    private OffsetDateTime creadaEn = OffsetDateTime.now();

    // getters/setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }
    public String getClienteEmail() { return clienteEmail; }
    public void setClienteEmail(String clienteEmail) { this.clienteEmail = clienteEmail; }
    public double getOrigenLat() { return origenLat; }
    public void setOrigenLat(double origenLat) { this.origenLat = origenLat; }
    public double getOrigenLon() { return origenLon; }
    public void setOrigenLon(double origenLon) { this.origenLon = origenLon; }
    public double getDestinoLat() { return destinoLat; }
    public void setDestinoLat(double destinoLat) { this.destinoLat = destinoLat; }
    public double getDestinoLon() { return destinoLon; }
    public void setDestinoLon(double destinoLon) { this.destinoLon = destinoLon; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Double getCostoEstimado() { return costoEstimado; }
    public void setCostoEstimado(Double costoEstimado) { this.costoEstimado = costoEstimado; }
    public Double getTiempoEstimadoHoras() { return tiempoEstimadoHoras; }
    public void setTiempoEstimadoHoras(Double tiempoEstimadoHoras) { this.tiempoEstimadoHoras = tiempoEstimadoHoras; }
    public OffsetDateTime getCreadaEn() { return creadaEn; }
    public void setCreadaEn(OffsetDateTime creadaEn) { this.creadaEn = creadaEn; }
}
