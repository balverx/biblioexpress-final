package ar.edu.unlar.biblioexpress.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PrestamoRequest(

    @NotBlank(message = "El codigo es obligatorio")
    String codigo,

    @Positive(message = "El id del socio debe ser positivo")
    int idSocio

) {}