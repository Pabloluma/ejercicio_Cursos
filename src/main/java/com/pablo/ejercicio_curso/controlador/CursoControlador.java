package com.pablo.ejercicio_curso.controlador;

import com.pablo.ejercicio_curso.model.Curso;
import com.pablo.ejercicio_curso.servicio.CursoServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CursoControlador {
    private final CursoServiceImpl cursoServiceImpl;
    public CursoControlador(CursoServiceImpl cursoServiceImpl) {
        this.cursoServiceImpl = cursoServiceImpl;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("cursos", cursoServiceImpl.listarCursos());
        return "index";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("curso", new Curso());
        return "formulario";
    }

    @PostMapping("guardar")
    public String guardar(@ModelAttribute("curso") Curso curso, Model model) {
//        En caso de que se pueda guardar siguiendo los criterios
//        puestos en el servicioImpl se redirige al comienzo de la aplicación
        if (cursoServiceImpl.guardarCurso(curso)){
            return "redirect:/";
        }else{
            model.addAttribute("curso", curso);
            model.addAttribute("mensajeError", "❌ No se pudo guardar el curso. El servicio ha fallado al procesar la solicitud.");
//            En caso de que no se pueda guardar se devuelve con la misma vista en la que está
//            y no se modifica lo que haya escrito
            return "formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Integer id, Model model) {
        Curso c = cursoServiceImpl.buscarporId(id);
        model.addAttribute("curso", c);
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id) {
        cursoServiceImpl.eliminarCurso(id);
        return "redirect:/";
    }

}
