package ar.utnfrc.tpi.catalogos.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Deposito {
    @Id
    @GeneratedValue
    private UUID id;
    private String nombre;
    private String direccion;
    private double lat;
    private double lon;
    private double costoEstadiaDia;

    // getters/setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public double getLat() { return lat; }
    public void setLat(double lat) { this.lat = lat; }
    public double getLon() { return lon; }
    public void setLon(double lon) { this.lon = lon; }
    public double getCostoEstadiaDia() { return costoEstadiaDia; }
    public void setCostoEstadiaDia(double costoEstadiaDia) { this.costoEstadiaDia = costoEstadiaDia; }
}
