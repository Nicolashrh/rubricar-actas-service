package cl.duoc.ecoreporte.actas.service;

import cl.duoc.ecoreporte.actas.exception.ActaNoEncontradaException;
import cl.duoc.ecoreporte.actas.exception.FolioDuplicadoException;
import cl.duoc.ecoreporte.actas.model.Acta;
import cl.duoc.ecoreporte.actas.repository.ActaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/** Lógica de negocio. El controlador solo recibe y responde; las reglas viven aquí. */
@Service
public class ActaService {

    private final ActaRepository repositorio;

    public ActaService(ActaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Acta> listar() {
        return repositorio.findAll();
    }

    public Acta obtener(Long id) {
        return repositorio.findById(id).orElseThrow(() -> new ActaNoEncontradaException(id));
    }

    public Acta crear(Acta acta) {
        if (repositorio.existsByFolio(acta.getFolio())) {
            throw new FolioDuplicadoException(acta.getFolio());
        }
        acta.setId(null); // el id lo asigna la base de datos, nunca el cliente
        return repositorio.save(acta);
    }

    public Acta actualizar(Long id, Acta datos) {
        Acta existente = obtener(id);
        boolean cambioFolio = !existente.getFolio().equals(datos.getFolio());
        if (cambioFolio && repositorio.existsByFolio(datos.getFolio())) {
            throw new FolioDuplicadoException(datos.getFolio());
        }
        existente.setFolio(datos.getFolio());
        existente.setEvaluador(datos.getEvaluador());
        existente.setRol(datos.getRol());
        existente.setModalidad(datos.getModalidad());
        existente.setEvaluado(datos.getEvaluado());
        existente.setNota(datos.getNota());
        existente.setFecha(datos.getFecha());
        return repositorio.save(existente);
    }

    public void eliminar(Long id) {
        Acta existente = obtener(id); // si no existe, responde 404
        repositorio.delete(existente);
    }
}
