package com.denm.matriculas.servicio.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.denm.matriculas.modelo.entidad.Matricula;
import com.denm.matriculas.repositorio.IMatriculaRepositorio;
import com.denm.matriculas.servicio.IMatriculaServicio;

@Service
@Component
public class MatriculasServicioImpl implements IMatriculaServicio {

    @Autowired
    public IMatriculaRepositorio repositorioMatricula;
    
    @Override
    public Matricula insertarMatricula(Matricula nuevaMatricula) {
        return repositorioMatricula.save(nuevaMatricula);
    }

    @Override
    public Matricula editarMatricula(int idMatricula) {
        return repositorioMatricula.findById(idMatricula).get();
    }

    @Override
    public void eliminarMatricula(int idMatricula) {
        repositorioMatricula.delete(editarMatricula(idMatricula));
    }

    @Override
    public List<Matricula> listarMatricula() {
        return repositorioMatricula.findAll();
    }
}
