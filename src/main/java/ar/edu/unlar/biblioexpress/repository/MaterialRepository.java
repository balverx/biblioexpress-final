package ar.edu.unlar.biblioexpress.repository;

import java.util.HashMap;

import org.springframework.stereotype.Repository;

import ar.edu.unlar.biblioexpress.model.Material;
import ar.edu.unlar.biblioexpress.model.Libro;
import ar.edu.unlar.biblioexpress.model.Revista;

@Repository
public class MaterialRepository {

    private HashMap<String, Material> materiales = new HashMap<>();

    public MaterialRepository() {

        Material libro1 = new Libro(
            "L001", "El Principito", true, "Antoine de Saint-Exupery");

        Material libro2 = new Libro(
            "L002", "Harry Potter", true, "J. K. Rowling");

        Material revista1 = new Revista(
            "R001", "Forbes", true, 20);

        Material revista2 = new Revista(
            "R002", "National Geographic", true, 45);

        materiales.put(libro1.getCodigo(), libro1);
        materiales.put(libro2.getCodigo(), libro2);
        materiales.put(revista1.getCodigo(), revista1);
        materiales.put(revista2.getCodigo(), revista2);
    }

    public boolean existe(String codigo) {
        return materiales.containsKey(codigo);
    }

    public Material buscar(String codigo) {
        return materiales.get(codigo);
    }

    public HashMap<String, Material> obtenerTodos() {
        return new HashMap<>(materiales);
    }
}