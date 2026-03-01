package com.Billy.apiBilly.controller;

import com.Billy.apiBilly.model.Estudiante;
import com.Billy.apiBilly.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    // ── GET /api/estudiantes 
    @GetMapping
    public ResponseEntity<List<Estudiante>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    // ── GET /api/estudiantes/{id} 
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Estudiante con id " + id + " no encontrado"));
    }

    // ── POST /api/estudiantes 
    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante estudiante) {
        Estudiante nuevo = service.crear(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // ── PUT /api/estudiantes/{id} 
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @RequestBody Estudiante datos) {
        return service.actualizar(id, datos)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Estudiante con id " + id + " no encontrado"));
    }

    // ── DELETE /api/estudiantes/{id} 
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        if (service.eliminar(id)) {
            return ResponseEntity.ok("Estudiante con id " + id + " eliminado");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Estudiante con id " + id + " no encontrado");
    }
}
