package ar.edu.unlar.biblioexpress.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;

import ar.edu.unlar.biblioexpress.service.PrestamoService;
import ar.edu.unlar.biblioexpress.dto.PrestamoRequest;
import ar.edu.unlar.biblioexpress.dto.DevolucionRequest;
import ar.edu.unlar.biblioexpress.dto.MaterialResponse;
import ar.edu.unlar.biblioexpress.dto.DevolucionResponse;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {

        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public MaterialResponse prestar(
            @Valid @RequestBody PrestamoRequest request) {

        return prestamoService.prestarMaterial(
            request.codigo(), request.idSocio());
    }

    @PostMapping("/devolver")
    public DevolucionResponse devolver(
            @Valid @RequestBody DevolucionRequest request) {

        return prestamoService.devolverMaterial(
            request.codigo(), request.diasAtraso());
    }
}