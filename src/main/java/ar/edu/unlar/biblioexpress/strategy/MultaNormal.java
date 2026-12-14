package ar.edu.unlar.biblioexpress.strategy;

public class MultaNormal implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 100;
    }
}
