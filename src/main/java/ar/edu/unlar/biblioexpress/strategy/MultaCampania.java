package ar.edu.unlar.biblioexpress.strategy;

public class MultaCampania implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 60;
    }
}