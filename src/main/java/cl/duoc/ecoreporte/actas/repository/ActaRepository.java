package cl.duoc.ecoreporte.actas.repository;

import cl.duoc.ecoreporte.actas.model.Acta;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA genera la implementación: findAll, findById, save, delete...
 * Los métodos "existsBy..." se derivan del nombre del método.
 */
public interface ActaRepository extends JpaRepository<Acta, Long> {
    boolean existsByFolio(String folio);
}
