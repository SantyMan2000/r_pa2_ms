package com.uce.ms.web.resource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.uce.ms.application.service.EstudianteService;
import com.uce.ms.application.service.MateriaService;
import com.uce.ms.application.service.MatriculaService;
import com.uce.ms.domain.model.Estudiante;
import com.uce.ms.domain.model.Materia;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/matriculas")
public class MatriculaResource {

    @Inject
    private EstudianteService estudianteService;

    @Inject
    private MateriaService materiaService;

    @Inject
    private MatriculaService matriculaService;

    @POST
    @Path("/estudiantes")
    public Map<String, Object> registrarEstudiantes(
            List<Estudiante> estudiantes) {

        long inicio = System.currentTimeMillis();

        estudianteService.guardarLista(estudiantes);

        long fin = System.currentTimeMillis();

        Map<String, Object> respuesta =
                new HashMap<>();

        respuesta.put(
                "registrosProcesados",
                estudiantes.size());

        respuesta.put(
                "tipoProcesamiento",
                estudiantes.size() > 10
                        ? "PARALELO"
                        : "SECUENCIAL");

        respuesta.put(
                "tiempoEjecucionMs",
                fin - inicio);

        return respuesta;
    }

    @POST
    @Path("/materias")
    public Map<String, Object> registrarMaterias(
            List<Materia> materias) {

        long inicio = System.currentTimeMillis();

        materiaService.guardarLista(materias);

        long fin = System.currentTimeMillis();

        Map<String, Object> respuesta =
                new HashMap<>();

        respuesta.put(
                "registrosProcesados",
                materias.size());

        respuesta.put(
                "tipoProcesamiento",
                materias.size() > 10
                        ? "PARALELO"
                        : "SECUENCIAL");

        respuesta.put(
                "tiempoEjecucionMs",
                fin - inicio);

        return respuesta;
    }

    @POST
    @Path("/{cedula}/{codigo}")
    public void matricular(
            @PathParam("cedula") String cedula,
            @PathParam("codigo") String codigo) {

        matriculaService.matricular(
                cedula,
                codigo);
    }

    @GET
    @Path("/estudiantes/{cedula}/materias")
    public List<Materia> consultarMaterias(
            @PathParam("cedula") String cedula) {

        return matriculaService
                .consultarMaterias(cedula);
    }

    @GET
    @Path("/materias/{codigo}/estudiantes")
    public List<Estudiante> consultarEstudiantes(
            @PathParam("codigo") String codigo) {

        return matriculaService
                .consultarEstudiantes(codigo);
    }

}