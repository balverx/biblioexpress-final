package ar.edu.unlar.biblioexpress.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record DevolucionRequest(

    @NotBlank(message = "El codigo es obligatorio")
    String codigo,

    @PositiveOrZero(message = "Los dias de atraso no pueden ser negativos")
    int diasAtraso

) {}