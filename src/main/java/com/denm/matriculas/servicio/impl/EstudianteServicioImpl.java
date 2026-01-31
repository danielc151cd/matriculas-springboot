package com.denm.matriculas.servicio.impl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.denm.matriculas.modelo.entidad.Estudiante;
import com.denm.matriculas.repositorio.IEstudianteRepositorio;
import com.denm.matriculas.servicio.IEstudianteServicio;

@Service
@Component

public class EstudianteServicioImpl implements IEstudianteServicio {

    @Autowired
    public IEstudianteRepositorio repositorioEstudiante;
    
    @Override
    public Estudiante insertarEstudiante(Estudiante nuevoEstudiante) {
        return repositorioEstudiante.save(nuevoEstudiante);
    }

    @Override
    public Estudiante editarEstudiante(int idEstudiante) {
        return repositorioEstudiante.findById(idEstudiante).get();
    }

    @Override
    public void eliminarEstudiante(int idEstudiante) {
        repositorioEstudiante.delete(editarEstudiante(idEstudiante));
    }

    @Override
    public List<Estudiante> listarEstudiante() {
        return repositorioEstudiante.findAll();
    }
}
