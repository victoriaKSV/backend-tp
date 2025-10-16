package ar.utnfrc.tpi.gateway;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HealthController {
    @GetMapping("/actuator/ping")
    public Map<String, String> ping() {
        return Map.of("status","ok");
    }
}
