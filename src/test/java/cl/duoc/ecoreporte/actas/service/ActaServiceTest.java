package cl.duoc.ecoreporte.actas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cl.duoc.ecoreporte.actas.exception.ActaNoEncontradaException;
import cl.duoc.ecoreporte.actas.exception.FolioDuplicadoException;
import cl.duoc.ecoreporte.actas.model.Acta;
import cl.duoc.ecoreporte.actas.repository.ActaRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Se prueba la lógica del servicio. El repositorio (la BD) se simula con Mockito. */
@ExtendWith(MockitoExtension.class)
class ActaServiceTest {

    @Mock
    private ActaRepository repositorio;

    @InjectMocks
    private ActaService servicio;

    private Acta acta(String folio) {
        Acta a = new Acta();
        a.setFolio(folio);
        a.setEvaluador("Capitán Morales");
        a.setRol("Instructor");
        a.setModalidad("Individual");
        a.setEvaluado("Alumno Pérez");
        a.setNota(5.5);
        a.setFecha("26/11/2026 10:00:00");
        return a;
    }

    @Test
    void crear_guardaElActaCuandoElFolioEsNuevo() {
        Acta nueva = acta("ACTA-1");
        when(repositorio.existsByFolio("ACTA-1")).thenReturn(false);
        when(repositorio.save(nueva)).thenReturn(nueva);

        Acta resultado = servicio.crear(nueva);

        assertEquals("ACTA-1", resultado.getFolio());
        verify(repositorio).save(nueva);
    }

    @Test
    void crear_ignoraElIdEnviadoPorElCliente() {
        Acta nueva = acta("ACTA-1");
        nueva.setId(99L);
        when(repositorio.existsByFolio("ACTA-1")).thenReturn(false);
        when(repositorio.save(nueva)).thenReturn(nueva);

        servicio.crear(nueva);

        assertNull(nueva.getId());
    }

    @Test
    void crear_lanzaExcepcionSiElFolioYaExiste() {
        when(repositorio.existsByFolio("ACTA-1")).thenReturn(true);

        assertThrows(FolioDuplicadoException.class, () -> servicio.crear(acta("ACTA-1")));
        verify(repositorio, never()).save(any());
    }

    @Test
    void obtener_lanzaExcepcionSiNoExiste() {
        when(repositorio.findById(5L)).thenReturn(Optional.empty());

        assertThrows(ActaNoEncontradaException.class, () -> servicio.obtener(5L));
    }

    @Test
    void actualizar_cambiaLaNotaDelActaExistente() {
        Acta existente = acta("ACTA-1");
        existente.setId(1L);
        Acta cambios = acta("ACTA-1");
        cambios.setNota(6.8);
        when(repositorio.findById(1L)).thenReturn(Optional.of(existente));
        when(repositorio.save(existente)).thenReturn(existente);

        Acta resultado = servicio.actualizar(1L, cambios);

        assertEquals(6.8, resultado.getNota());
    }

    @Test
    void actualizar_rechazaCambiarElFolioPorUnoQueYaExiste() {
        Acta existente = acta("ACTA-1");
        existente.setId(1L);
        when(repositorio.findById(1L)).thenReturn(Optional.of(existente));
        when(repositorio.existsByFolio("ACTA-2")).thenReturn(true);

        assertThrows(FolioDuplicadoException.class, () -> servicio.actualizar(1L, acta("ACTA-2")));
        verify(repositorio, never()).save(any());
    }

    @Test
    void eliminar_borraElActaExistente() {
        Acta existente = acta("ACTA-1");
        when(repositorio.findById(1L)).thenReturn(Optional.of(existente));

        servicio.eliminar(1L);

        verify(repositorio).delete(existente);
    }

    @Test
    void eliminar_lanzaExcepcionSiNoExiste() {
        when(repositorio.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ActaNoEncontradaException.class, () -> servicio.eliminar(1L));
        verify(repositorio, never()).delete(any());
    }
}
