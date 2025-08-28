package Exercicio3;

public class Esfera {
    private double raio;

    public Esfera(double raio) {
        if (raio < 0) {
            throw new IllegalArgumentException("O raio não pode ser negativo.");
        }
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio < 0) {
            throw new IllegalArgumentException("O raio não pode ser negativo.");
        }
        this.raio = raio;
    }

    public double calcularArea() {
        return 4 * 3.1415 * (raio * raio);
    }

    public double calcularVolume() {
        return (4.0 / 3.0) * 3.1415 * (raio * raio * raio);
    }

    public void exibirDados() {
        System.out.println("Raio: " + raio);
        System.out.printf("Área: %.2f\n", calcularArea());
        System.out.printf("Volume: %.2f\n", calcularVolume());
    }
}

