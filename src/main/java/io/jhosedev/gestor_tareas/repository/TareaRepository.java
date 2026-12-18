package io.jhosedev.gestor_tareas.repository;

import io.jhosedev.gestor_tareas.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository <Tarea, Long>{

}
