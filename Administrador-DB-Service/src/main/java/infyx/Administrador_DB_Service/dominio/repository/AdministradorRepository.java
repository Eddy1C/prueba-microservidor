package infyx.Administrador_DB_Service.dominio.repository;

import infyx.Administrador_DB_Service.persistence.entity.AdministradorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministradorRepository extends JpaRepository<AdministradorEntity, Long> {
}
