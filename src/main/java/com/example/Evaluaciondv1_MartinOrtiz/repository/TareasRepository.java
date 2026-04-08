package com.example.Evaluaciondv1_MartinOrtiz.repository;

import com.example.Evaluaciondv1_MartinOrtiz.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TareasRepository {

    private List<Tarea> listaTareas = new ArrayList<>();

    public TareasRepository() {
        listaTareas.add(new Tarea(1L, "Prueba", "correo@test.com", "123456789", true));
    }

    public List<Tarea> obtenerTareas() {
        return listaTareas;
    }

    public Tarea buscarPorId(Long id) {
        for (Tarea t : listaTareas) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    public Tarea guardar(Tarea tarea) {
        listaTareas.add(tarea);
        return tarea;
    }

    public Tarea actualizar(Tarea tarea) {
        for (int i = 0; i < listaTareas.size(); i++) {
            if (listaTareas.get(i).getId().equals(tarea.getId())) {
                listaTareas.set(i, tarea);
                return tarea;
            }
        }
        return null;
    }

    public void eliminar(Long id) {
        listaTareas.removeIf(t -> t.getId().equals(id));
    }
}