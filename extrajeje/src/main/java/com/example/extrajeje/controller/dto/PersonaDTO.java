package com.example.extrajeje.controller.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {

    private String apellidoM;

    private String nombre;

    private String apellidoP;

    private Integer edad;

    @Email(message = "Debes ingresar un correo valido")
    private String correo;

}
