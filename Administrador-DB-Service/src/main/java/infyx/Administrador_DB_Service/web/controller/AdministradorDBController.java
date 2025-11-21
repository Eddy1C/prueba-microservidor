package infyx.Administrador_DB_Service.web.controller;

import infyx.Administrador_DB_Service.dominio.repository.AdministradorRepository;
import infyx.Administrador_DB_Service.persistence.entity.AdministradorEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/administrador")
public class AdministradorDBController {

    private final AdministradorRepository repository;

    public AdministradorDBController(AdministradorRepository administradorRepository){
        this.repository = administradorRepository;
    }

    @GetMapping
    public List<AdministradorEntity> listarAdministradores(){
        return repository.findAll();
    }

    @PostMapping
    public AdministradorEntity guardar(@RequestBody AdministradorEntity admin){
        return repository.save(admin);
    }
}
