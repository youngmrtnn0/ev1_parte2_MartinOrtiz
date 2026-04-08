package com.example.Evaluaciondv1_MartinOrtiz.controller;

import com.example.Evaluaciondv1_MartinOrtiz.model.Tarea;
import com.example.Evaluaciondv1_MartinOrtiz.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    @GetMapping
    public List<Tarea> listar() {
        return service.obtenerTareas();
    }

    @GetMapping("/{id}")
    public Tarea obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @GetMapping("/activo/{activo}")
    public List<Tarea> filtrar(@PathVariable boolean activo) {
        return service.buscarPorActivo(activo);
    }

    @PostMapping
    public Tarea crear(@Valid @RequestBody Tarea tarea) {
        return service.guardar(tarea);
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @Valid @RequestBody Tarea tarea) {
        return service.actualizar(id, tarea);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Tarea eliminada";
    }
}