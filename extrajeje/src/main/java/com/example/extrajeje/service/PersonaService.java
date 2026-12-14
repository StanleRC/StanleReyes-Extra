package com.example.extrajeje.service;

import com.example.extrajeje.controller.dto.PersonaDTO;
import com.example.extrajeje.model.Persona;
import com.example.extrajeje.repository.PersonaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Transactional
    public Persona registrar(PersonaDTO payload){
        if (payload.getNombre() == null || payload.getNombre().isBlank()) {
            throw new RuntimeException("El nombre es obligatorio");
        }
        if (payload.getApellidoP() == null || payload.getApellidoP().isBlank()) {
            throw new RuntimeException("El apellido paterno es obligatorio");
        }
        if (payload.getEdad() == null || payload.getEdad() < 18){
            throw new RuntimeException("La edad debe ser de minimo 18");
        }

        Persona nueva = new Persona();
        nueva.setNombre(payload.getNombre());
        nueva.setPrimerApellido(payload.getApellidoP());
        nueva.setSegundoApellido(payload.getApellidoM());
        nueva.setEdad(payload.getEdad());
        nueva.setCorreo(payload.getCorreo());

        return personaRepository.save(nueva);
    }

    @Transactional
    public Persona actualizar(Long id, PersonaDTO payload){
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La persona no existe"));

        if (payload.getNombre() != null && !payload.getNombre().isBlank()) {
            persona.setNombre(payload.getNombre());
        }
        if (payload.getApellidoP() != null && !payload.getApellidoP().isBlank()) {
            persona.setPrimerApellido(payload.getApellidoP());
        }
        if (payload.getApellidoM() != null && !payload.getApellidoM().isBlank()) {
            persona.setSegundoApellido(payload.getApellidoM());
        }
        if (payload.getEdad() != null) {
            if (payload.getEdad() < 18) {
                throw new RuntimeException("La edad debe ser de minimo 18");
            }
            persona.setEdad(payload.getEdad());
        }
        if (payload.getCorreo() != null && !payload.getCorreo().isBlank()) {
            persona.setCorreo(payload.getCorreo());
        }

        return personaRepository.save(persona);

    }

    @Transactional
    public List<Persona> consultarTodo(){
        return personaRepository.findAll();
    }

    @Transactional
    public Persona consultarPorId(Long id){
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La persona no existe"));

        return persona;

    }

}
