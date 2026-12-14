package ar.edu.unlar.biblioexpress.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ar.edu.unlar.biblioexpress.service.SocioService;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private SocioService socioService;

    public SocioController(SocioService socioService) {

        this.socioService = socioService;
    }

    @PostMapping("/depurar-duplicados")
    public ArrayList<String> depurarDuplicados(
            @RequestBody ArrayList<String> dnis) {

        return socioService.depurarDuplicados(dnis);
    }
}