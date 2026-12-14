package ar.edu.unlar.biblioexpress.service;

import java.util.ArrayList;
import java.util.HashSet;

import org.springframework.stereotype.Service;

@Service
public class SocioService {

    public ArrayList<String> depurarDuplicados(ArrayList<String> dnis) {

        HashSet<String> dnisUnicos = new HashSet<>();

        ArrayList<String> respuesta = new ArrayList<>();

        for (String dni : dnis) {

            if (!dnisUnicos.contains(dni)) {

                dnisUnicos.add(dni);
                respuesta.add(dni);
            }
        }

        return respuesta;
    }
}