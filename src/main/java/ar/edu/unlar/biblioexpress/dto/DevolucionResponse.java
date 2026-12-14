package ar.edu.unlar.biblioexpress.dto;

public record DevolucionResponse(

    String codigo,
    String titulo,
    boolean disponible,
    int diasAtraso,
    double multa

) {}