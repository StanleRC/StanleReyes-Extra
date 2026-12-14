package com.example.extrajeje.controller;

import com.example.extrajeje.controller.dto.PersonaDTO;
import com.example.extrajeje.model.Persona;
import com.example.extrajeje.service.PersonaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/extra")
@CrossOrigin("*")
public class PersonController {

    private final PersonaService personaService;

    public PersonController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @PostMapping("/registrar")
    public ResponseEntity<Persona> registrar(@RequestBody @Valid PersonaDTO payload) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaService.registrar(payload));
    }


    @GetMapping("/{id}")
    public ResponseEntity<Persona> listarPorID(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaService.consultarPorId(id));
    }


    @GetMapping("/verTodo")
    public ResponseEntity<List<Persona>> listarTodo() {
        return ResponseEntity.status(HttpStatus.CREATED).body(personaService.consultarTodo());
    }

    @PatchMapping("/actualizar/{id}")
    public ResponseEntity<Persona> actualizar(@PathVariable Long id, @RequestBody @Valid PersonaDTO payload) {
        return ResponseEntity.ok(personaService.actualizar(id, payload));
    }
}
