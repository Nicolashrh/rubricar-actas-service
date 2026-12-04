package cl.duoc.ecoreporte.actas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Entidad Acta: una fila de la tabla "actas".
 * Representa el acta oficial que emite la app al terminar una evaluación con rúbrica.
 */
@Entity
@Table(name = "actas")
public class Acta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // El folio es único: no pueden existir dos actas con el mismo folio.
    @NotBlank(message = "El folio es obligatorio")
    @Column(nullable = false, unique = true)
    private String folio;

    @NotBlank(message = "El evaluador es obligatorio")
    @Column(nullable = false)
    private String evaluador;

    @NotBlank(message = "El rol es obligatorio")
    @Column(nullable = false)
    private String rol;

    @NotBlank(message = "La modalidad es obligatoria")
    @Column(nullable = false)
    private String modalidad;

    @NotBlank(message = "El evaluado es obligatorio")
    @Column(nullable = false)
    private String evaluado;

    @NotNull(message = "La nota es obligatoria")
    @DecimalMin(value = "1.0", message = "La nota mínima es 1.0")
    @DecimalMax(value = "7.0", message = "La nota máxima es 7.0")
    @Column(nullable = false)
    private Double nota;

    @NotBlank(message = "La fecha es obligatoria")
    @Column(nullable = false)
    private String fecha;

    public Acta() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }

    public String getEvaluador() { return evaluador; }
    public void setEvaluador(String evaluador) { this.evaluador = evaluador; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }

    public String getEvaluado() { return evaluado; }
    public void setEvaluado(String evaluado) { this.evaluado = evaluado; }

    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
