package io.jhosedev.gestor_tareas.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@JsonPropertyOrder({"id", "titulo", "completada"})
@Entity
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank
    private String titulo;

    private boolean completada;

    public Long getId(){return id;}
    public void setId(Long id){this.id= id;}

    public String getTitulo(){return titulo;}
    public void setTitulo(String titulo){this.titulo = titulo;}

    public boolean isCompletada(){return completada;}
    public void setCompletada(boolean completada){this.completada = completada;}
}
