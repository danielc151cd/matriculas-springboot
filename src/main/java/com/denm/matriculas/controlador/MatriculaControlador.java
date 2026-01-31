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
import com.denm.matriculas.servicio.IMatriculaServicio;

@RestController
@RequestMapping("/api/matricula")
public class MatriculaControlador {

    @Autowired
    private IMatriculaServicio servicioMatricula;

    @GetMapping
    public List<Matricula> listarMatricula() {
        return servicioMatricula.listarMatricula();
    }

    @PostMapping
    public Matricula crearMatricula(@RequestBody Matricula matricula) {
        return servicioMatricula.insertarMatricula(matricula);
    }

    @GetMapping("/{id}")
    public Matricula editarMatricula(@PathVariable int id) {
        return servicioMatricula.editarMatricula(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarMatricula(@PathVariable int id) {
        servicioMatricula.eliminarMatricula(id);
    }
}
