package com.pablo.ejercicio_curso.servicio;

import com.pablo.ejercicio_curso.model.Curso;

import java.util.List;

public interface CursoServicio {
    List<Curso> listarCursos();
    Curso buscarporId(int id);
    boolean guardarCurso(Curso curso);
    void eliminarCurso(int id);
}
