package com.Billy.apiBilly.service;

import com.Billy.apiBilly.model.Estudiante;
import com.Billy.apiBilly.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repo;

    // Obtener todos
    public List<Estudiante> obtenerTodos() {
        return repo.findAll();
    }

    // Obtener por ID
    public Optional<Estudiante> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    // Crear
    public Estudiante crear(Estudiante e) {
        return repo.save(e);
    }

    // Actualizar
    public Optional<Estudiante> actualizar(Long id, Estudiante datos) {
        return repo.findById(id).map(e -> {
            if (datos.getNombre()   != null) e.setNombre(datos.getNombre());
            if (datos.getApellido() != null) e.setApellido(datos.getApellido());
            if (datos.getEmail()    != null) e.setEmail(datos.getEmail());
            if (datos.getCarrera()  != null) e.setCarrera(datos.getCarrera());
            if (datos.getSemestre() != null) e.setSemestre(datos.getSemestre());
            if (datos.getPromedio() != null) e.setPromedio(datos.getPromedio());
            return repo.save(e);
        });
    }

    // Eliminar
    public boolean eliminar(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
