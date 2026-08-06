package com.uce.ms.application.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.uce.ms.domain.model.Estudiante;
import com.uce.ms.infraestructure.repository.EstudianteRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    public void guardarLista(List<Estudiante> estudiantes) {
        if (estudiantes.size() <= 10) {
            estudiantes.forEach(estudianteRepository::persist);
        } else {
            CompletableFuture<?>[] tareas = estudiantes.stream()
                    .map(est -> CompletableFuture.runAsync(
                            () -> estudianteRepository.persist(est)))
                    .toArray(CompletableFuture[]::new);

            CompletableFuture.allOf(tareas).join();
        }
    }

    public void guardar(Estudiante estudiante) {
        estudianteRepository.persist(estudiante);
    }

    public List<Estudiante> listar() {
        return this.estudianteRepository.listAll();
    }

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepository.findById(id);
    }

   
    public Estudiante buscarPorCedula(String cedula) {
      
        return this.estudianteRepository.find("cedula", cedula).firstResult();
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.deleteById(id);
    }
}