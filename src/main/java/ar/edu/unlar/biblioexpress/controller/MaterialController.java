package ar.edu.unlar.biblioexpress.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import ar.edu.unlar.biblioexpress.service.PrestamoService;
import ar.edu.unlar.biblioexpress.dto.MaterialResponse;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private PrestamoService prestamoService;

    public MaterialController(PrestamoService prestamoService) {

        this.prestamoService = prestamoService;
    }

    @GetMapping("/disponibles")
    public ArrayList<MaterialResponse> listarDisponibles() {

        return prestamoService.listarDisponibles();
    }
}