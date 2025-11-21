package infyx.Administrador_Service.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/administrador")
public class AdministradorController {

    @Autowired
    private RestTemplate restTemplate;

    // Nombre del servicio registrado en Eureka
    private final String DB_SERVICE_URL = "http://Administrador-DB-Service/db/administrador";

    @GetMapping
    public List<?> listar() {
        // Llamada GET al microservicio de base de datos usando Eureka
        return restTemplate.getForObject(DB_SERVICE_URL, List.class);
    }

    @PostMapping
    public Object crear(@RequestBody Map<String, Object> admin) {
        // Llamada POST al microservicio de base de datos
        return restTemplate.postForObject(DB_SERVICE_URL, admin, Object.class);
    }
}