package io.jhosedev.gestor_tareas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.jhosedev.gestor_tareas.model.Tarea;
import io.jhosedev.gestor_tareas.repository.TareaRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    private final TareaRepository repository;

    public TareaController(TareaRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Tarea> listar(){
        return repository.findAll();
    }

    //esto nos permite listar toda la data insertada o guardada
    @GetMapping("/{id}")
    public Tarea obtener(@PathVariable Long id){
        return repository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarea no encontrada"));
    }

    //nos permite inserta o crear datos en la base de datos
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crear(@Valid @RequestBody Tarea tarea){
        return repository.save(tarea);
    }

    //nos permite actualizar toda una data completa
    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @Valid @RequestBody Tarea datos){
        Tarea tarea = obtener (id);
        tarea.setTitulo(datos.getTitulo());
        tarea.setCompletada(datos.isCompletada());
        return repository.save(tarea);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id){
        repository.delete(obtener(id));
    }
}
