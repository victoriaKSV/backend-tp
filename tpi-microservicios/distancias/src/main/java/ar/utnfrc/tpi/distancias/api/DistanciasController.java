package ar.utnfrc.tpi.distancias.api;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/distancias")
public class DistanciasController {

    // DTOs simples en vez de records
    public static class Punto {
        public double lat;
        public double lon;
        public Punto() {}
        public Punto(double lat, double lon) { this.lat = lat; this.lon = lon; }
    }
    public static class Req {
        public Punto origen;
        public Punto destino;
        public Req() {}
        public Req(Punto origen, Punto destino) { this.origen = origen; this.destino = destino; }
    }

    @PostMapping
    public Map<String,Object> calcular(@RequestBody Req req){
        double km = haversine(req.origen.lat, req.origen.lon, req.destino.lat, req.destino.lon);
        double velocidadProm = 60.0; // km/h
        double durHoras = km / velocidadProm;

        Map<String,Object> resp = new HashMap<>();
        resp.put("km", km);
        resp.put("duracionHoras", durHoras);
        return resp;
    }

    private static double haversine(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371.0; // km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2)*Math.sin(dLat/2)
                + Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon/2)*Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }
}
