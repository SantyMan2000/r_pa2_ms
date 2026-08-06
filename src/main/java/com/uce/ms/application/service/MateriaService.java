package com.uce.ms.application.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.uce.ms.domain.model.Materia;
import com.uce.ms.infraestructure.repository.MateriaRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaService {

    @Inject
    private MateriaRepositoryImpl materiaRepository;

    public void guardarLista(List<Materia> materias) {
        if (materias.size() <= 10) {
            materias.forEach(materiaRepository::persist);
        } else {
            CompletableFuture<?>[] tareas = materias.stream()
                    .map(mat -> CompletableFuture.runAsync(
                            () -> materiaRepository.persist(mat)))
                    .toArray(CompletableFuture[]::new);

            CompletableFuture.allOf(tareas).join();
        }
    }

    public void guardar(Materia materia) {
        this.materiaRepository.persist(materia);
    }

    public List<Materia> listar() {
        return this.materiaRepository.listAll();
    }

    public Materia buscarPorId(Integer id) {
        return this.materiaRepository.findById(id);
    }

  
    public Materia buscarPorCodigo(String codigo) {
        
        return this.materiaRepository.find("codigo", codigo).firstResult();
    }

    public void eliminar(Integer id) {
        this.materiaRepository.deleteById(id);
    }
}