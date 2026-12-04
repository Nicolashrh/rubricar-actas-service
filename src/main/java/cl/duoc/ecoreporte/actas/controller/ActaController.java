package cl.duoc.ecoreporte.actas.controller;

import cl.duoc.ecoreporte.actas.model.Acta;
import cl.duoc.ecoreporte.actas.service.ActaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoints REST de actas (prefijo /api/v1/actas).
 *   GET    /api/v1/actas        -> lista todas
 *   GET    /api/v1/actas/{id}   -> una por id (404 si no existe)
 *   POST   /api/v1/actas        -> crea (201; 400 si datos inválidos; 409 si el folio ya existe)
 *   PUT    /api/v1/actas/{id}   -> reemplaza los datos (200; 404; 400; 409)
 *   DELETE /api/v1/actas/{id}   -> elimina (204; 404)
 */
@RestController
@RequestMapping("/api/v1/actas")
public class ActaController {

    private final ActaService servicio;

    public ActaController(ActaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Acta> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Acta obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Acta crear(@Valid @RequestBody Acta acta) {
        return servicio.crear(acta);
    }

    @PutMapping("/{id}")
    public Acta actualizar(@PathVariable Long id, @Valid @RequestBody Acta acta) {
        return servicio.actualizar(id, acta);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
