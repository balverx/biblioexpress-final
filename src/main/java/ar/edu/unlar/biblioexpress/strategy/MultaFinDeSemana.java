package ar.edu.unlar.biblioexpress.strategy;

public class MultaFinDeSemana implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 100 + 200;
    }
}