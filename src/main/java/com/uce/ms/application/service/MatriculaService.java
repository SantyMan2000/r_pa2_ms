package com.uce.ms.application.service;

import java.util.List;

import com.uce.ms.domain.model.Estudiante;
import com.uce.ms.domain.model.Materia;
import com.uce.ms.infraestructure.repository.EstudianteRepositoryImpl;
import com.uce.ms.infraestructure.repository.MateriaRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    @Inject
    private MateriaRepositoryImpl materiaRepository;

    public void matricular(String cedula, String codigoMateria) {

      
        Estudiante estudiante = estudianteRepository.find("cedula", cedula).firstResult();
        Materia materia = materiaRepository.find("codigo", codigoMateria).firstResult();

        if (estudiante != null && materia != null) {
            materia.getEstudiantes().add(estudiante);
          
        }
    }

    public List<Materia> consultarMaterias(String cedula) {

        Estudiante estudiante = estudianteRepository.find("cedula", cedula).firstResult();

      
        if (estudiante != null) {
            return estudiante.getMaterias();
        }
        return null; 
    }

    public List<Estudiante> consultarEstudiantes(String codigoMateria) {

        Materia materia = materiaRepository.find("codigo", codigoMateria).firstResult();

      
        if (materia != null) {
            return materia.getEstudiantes();
        }
        return null;
    }
}