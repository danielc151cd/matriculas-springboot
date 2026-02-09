package com.denm.matriculas.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.denm.matriculas.modelo.entidad.Matricula;
import com.denm.matriculas.servicio.ICursoServicio;
import com.denm.matriculas.servicio.IEstudianteServicio;
import com.denm.matriculas.servicio.IMatriculaServicio;

@RestController
@RequestMapping("/api/matricula")
public class MatriculaControlador {

    @Autowired
    private ICursoServicio servicioCurso;
    @Autowired
    private IEstudianteServicio servicioEstudiante;
    @Autowired
    private IMatriculaServicio servicioMatricula;
    @GetMapping
    public List <Matricula> listarMatricula(){
    	return servicioMatricula.listarMatricula();
    }
    @PostMapping
    public Matricula insertarMatricula(@RequestBody  Matricula matricula) {
        if(matricula.getFkIdCurso() != null &&
        		matricula.getFkIdCurso().getIdCurso() > 0 &&
        		matricula.getFkIdEstudiante() != null &&
        		matricula.getFkIdEstudiante().getIdEstudiante() > 0) {
        	Curso curso = servicioCurso.editarCurso(
        			matricula.getFkIdCurso().getIdCurso());
        	
        }
        	
        
    }
    
    
}
