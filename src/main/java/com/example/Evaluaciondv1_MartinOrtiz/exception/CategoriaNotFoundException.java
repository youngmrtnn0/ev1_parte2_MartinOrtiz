package com.example.Evaluaciondv1_MartinOrtiz.exception;

public class CategoriaNotFoundException extends RuntimeException {

    public CategoriaNotFoundException(int id) {
        super("Categoria con id " + id + " no encontrado/a");
    }

}
