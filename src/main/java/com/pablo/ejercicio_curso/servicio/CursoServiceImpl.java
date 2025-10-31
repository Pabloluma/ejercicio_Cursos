package com.pablo.ejercicio_curso.servicio;

import com.pablo.ejercicio_curso.model.Curso;
import com.pablo.ejercicio_curso.repositorio.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoServiceImpl implements CursoServicio {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso buscarporId(int id) {
        return cursoRepository.findById((long) id).orElse(null) ;
    }

    @Override
    public boolean guardarCurso(Curso curso) {
        String nombreCurso = curso.getNombre();
        List<Curso> cursosExistentes = cursoRepository.findByNombre(nombreCurso);


        if (!curso.getNombre().trim().isEmpty() && !curso.getDescripcion().trim().isEmpty()) {
            cursoRepository.save(curso);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void eliminarCurso(int id) {
        cursoRepository.deleteById((long) id);

    }
}
