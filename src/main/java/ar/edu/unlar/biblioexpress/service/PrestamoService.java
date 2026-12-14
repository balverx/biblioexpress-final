package ar.edu.unlar.biblioexpress.service;

import java.util.HashMap;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import ar.edu.unlar.biblioexpress.model.Material;
import ar.edu.unlar.biblioexpress.model.Socio;
import ar.edu.unlar.biblioexpress.model.SocioRegular;
import ar.edu.unlar.biblioexpress.model.SocioPremium;

import ar.edu.unlar.biblioexpress.repository.MaterialRepository;

import ar.edu.unlar.biblioexpress.strategy.MultaStrategy;
import ar.edu.unlar.biblioexpress.strategy.MultaNormal;

import ar.edu.unlar.biblioexpress.dto.MaterialResponse;
import ar.edu.unlar.biblioexpress.dto.DevolucionResponse;

import ar.edu.unlar.biblioexpress.exception.MaterialNoEncontradoException;
import ar.edu.unlar.biblioexpress.exception.MaterialNoDisponibleException;
import ar.edu.unlar.biblioexpress.exception.MaterialNoPrestadoException;
import ar.edu.unlar.biblioexpress.exception.SocioNoEncontradoException;


@Service
public class PrestamoService {

    private MaterialRepository materialRepository;

    private HashMap<Integer, Socio> socios = new HashMap<>();

    private HashMap<String, Socio> prestamos = new HashMap<>();

    private MultaStrategy estrategia = new MultaNormal();

    public PrestamoService(MaterialRepository materialRepository) {

        this.materialRepository = materialRepository;

        Socio socio1 = new SocioRegular(1, "Santiago");
        Socio socio2 = new SocioPremium(2, "Juan");

        socios.put(socio1.getId(), socio1);
        socios.put(socio2.getId(), socio2);
    }

    public MaterialResponse prestarMaterial(String codigo, int idSocio) {

        if (!materialRepository.existe(codigo)) {

            throw new MaterialNoEncontradoException(
                "El material no existe");
        }

        if (!socios.containsKey(idSocio)) {

            throw new SocioNoEncontradoException(
                "El socio no existe");
        }

        Material material = materialRepository.buscar(codigo);

        if (!material.isDisponible()) {

            throw new MaterialNoDisponibleException(
                "El material ya esta prestado");
        }

        Socio socio = socios.get(idSocio);

        material.prestar();

        prestamos.put(codigo, socio);

        MaterialResponse respuesta = new MaterialResponse(
            material.getCodigo(),
            material.getTitulo(),
            material.isDisponible()
        );

        return respuesta;
    }

    public DevolucionResponse devolverMaterial(String codigo, int diasAtraso) {

        if (!materialRepository.existe(codigo)) {

            throw new MaterialNoEncontradoException(
                "El material no existe");
        }

        Material material = materialRepository.buscar(codigo);

        if (material.isDisponible() || !prestamos.containsKey(codigo)) {

            throw new MaterialNoPrestadoException(
                "El material no esta prestado");
        }

        Socio socio = prestamos.get(codigo);

        double multa = 0;

        if (diasAtraso > 0) {

            multa = estrategia.calcular(diasAtraso);

            multa = socio.aplicarBeneficio(multa);
        }

        material.devolver();

        prestamos.remove(codigo);

        DevolucionResponse respuesta = new DevolucionResponse(
            material.getCodigo(),
            material.getTitulo(),
            material.isDisponible(),
            diasAtraso,
            multa
        );

        return respuesta;
    }

    public ArrayList<MaterialResponse> listarDisponibles() {

        ArrayList<MaterialResponse> respuesta = new ArrayList<>();

        for (Material material : materialRepository.obtenerTodos().values()) {

            if (material.isDisponible()) {

                MaterialResponse dto = new MaterialResponse(
                    material.getCodigo(),
                    material.getTitulo(),
                    material.isDisponible()
                );

                respuesta.add(dto);
            }
        }

        return respuesta;
    }

    public void cambiarEstrategia(MultaStrategy estrategia) {

        this.estrategia = estrategia;
    }
}