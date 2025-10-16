package ar.utnfrc.tpi.solicitudes.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class DistanciasClient {

    private final RestClient http;
    private final String baseUrl;

    // Lee de env/properties: DISTANCIAS_URL=http://distancias:8080/api/distancias (docker)
    public DistanciasClient(RestClient.Builder builder,
                            @Value("${DISTANCIAS_URL:http://localhost:8082/api/distancias}") String baseUrl) {
        this.baseUrl = baseUrl;
        this.http = builder.build();
    }

    public Map<String, Object> calcular(double oLat, double oLon, double dLat, double dLon) {
        Map<String, Object> body = Map.of(
                "origen", Map.of("lat", oLat, "lon", oLon),
                "destino", Map.of("lat", dLat, "lon", dLon)
        );

        // Reenvía el Bearer del usuario si existe
        String bearer = resolveBearerToken();

        return http.post()
                .uri(baseUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .headers(h -> { if (bearer != null) h.set(HttpHeaders.AUTHORIZATION, "Bearer " + bearer); })
                .body(body)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }

    private String resolveBearerToken() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth instanceof JwtAuthenticationToken jwt) {
            return jwt.getToken().getTokenValue();
        }
        return null;
    }
}
