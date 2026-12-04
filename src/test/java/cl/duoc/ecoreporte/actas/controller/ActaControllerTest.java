package cl.duoc.ecoreporte.actas.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import cl.duoc.ecoreporte.actas.exception.ActaNoEncontradaException;
import cl.duoc.ecoreporte.actas.exception.FolioDuplicadoException;
import cl.duoc.ecoreporte.actas.model.Acta;
import cl.duoc.ecoreporte.actas.service.ActaService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Prueba la capa HTTP (códigos de estado y JSON). El servicio se simula con @MockBean. */
@WebMvcTest(ActaController.class)
class ActaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActaService servicio;

    private static final String JSON_VALIDO = """
            {"folio":"ACTA-1","evaluador":"Capitán Morales","rol":"Instructor",
             "modalidad":"Individual","evaluado":"Alumno Pérez","nota":5.5,
             "fecha":"26/11/2026 10:00:00"}
            """;

    @Test
    void get_listaDevuelve200ConLaLista() throws Exception {
        Acta a = new Acta();
        a.setFolio("ACTA-1");
        when(servicio.listar()).thenReturn(List.of(a));

        mockMvc.perform(get("/api/v1/actas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].folio").value("ACTA-1"));
    }

    @Test
    void get_porIdInexistenteDevuelve404() throws Exception {
        when(servicio.obtener(9L)).thenThrow(new ActaNoEncontradaException(9L));

        mockMvc.perform(get("/api/v1/actas/9"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void post_conDatosValidosDevuelve201() throws Exception {
        Acta guardada = new Acta();
        guardada.setId(1L);
        guardada.setFolio("ACTA-1");
        when(servicio.crear(any(Acta.class))).thenReturn(guardada);

        mockMvc.perform(post("/api/v1/actas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON_VALIDO))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void post_conNotaFueraDeRangoDevuelve400() throws Exception {
        String json = JSON_VALIDO.replace("5.5", "9.9");

        mockMvc.perform(post("/api/v1/actas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.campos.nota").exists());
    }

    @Test
    void post_conFolioRepetidoDevuelve409() throws Exception {
        when(servicio.crear(any(Acta.class))).thenThrow(new FolioDuplicadoException("ACTA-1"));

        mockMvc.perform(post("/api/v1/actas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JSON_VALIDO))
                .andExpect(status().isConflict());
    }

    @Test
    void delete_devuelve204() throws Exception {
        mockMvc.perform(delete("/api/v1/actas/1"))
                .andExpect(status().isNoContent());
    }
}
