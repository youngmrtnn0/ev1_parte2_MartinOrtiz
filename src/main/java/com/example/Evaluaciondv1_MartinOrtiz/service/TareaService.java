package com.example.Evaluaciondv1_MartinOrtiz.service;

import com.example.Evaluaciondv1_MartinOrtiz.model.Tarea;
import com.example.Evaluaciondv1_MartinOrtiz.repository.TareasRepository;
import com.example.Evaluaciondv1_MartinOrtiz.exception.TareaNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareasRepository repository;

    public List<Tarea> obtenerTareas() {
        return repository.obtenerTareas();
    }

    public Tarea obtenerPorId(Long id) {
        Tarea tarea = repository.buscarPorId(id);

        if (tarea == null) {
            throw new TareaNotFoundException(id);
        }

        return tarea;
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getNombre() == null || tarea.getNombre().isEmpty()) {
            throw new RuntimeException("El nombre es obligatorio");
        }
        return repository.guardar(tarea);
    }

    public Tarea actualizar(Long id, Tarea tarea) {
        Tarea existente = repository.buscarPorId(id);

        if (existente == null) {
            throw new TareaNotFoundException(id);
        }

        tarea.setId(id);
        return repository.actualizar(tarea);
    }

    public void eliminar(Long id) {
        Tarea tarea = repository.buscarPorId(id);

        if (tarea == null) {
            throw new TareaNotFoundException(id);
        }

        repository.eliminar(id);
    }

    public List<Tarea> buscarPorActivo(boolean activo) {
        List<Tarea> resultado = new java.util.ArrayList<>();

        for (Tarea t : repository.obtenerTareas()) {
            if (t.isActivo() == activo) {
                resultado.add(t);
            }
        }

        return resultado;
    }
}