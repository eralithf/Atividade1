package Exercicio6;

public class Cilindro {
    private double raio;
    private double altura;

    public Cilindro(double raio, double altura) {
        if (raio < 0 || altura < 0) {
            throw new IllegalArgumentException("Valores não podem ser negativos.");
        }
        this.raio = raio;
        this.altura = altura;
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

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura < 0) {
            throw new IllegalArgumentException("A altura não pode ser negativa.");
        }
        this.altura = altura;
    }

    public double calcularAreaLateral() {
        return 2 * 3.1415 * raio * altura;
    }

    public double calcularAreaTotal() {
        return 2 * 3.1415 * raio * (altura + raio);
    }

    public double calcularVolume() {
        return 3.1415 * raio * raio * altura;
    }

    public void exibirDados() {
        System.out.println("Raio: " + raio);
        System.out.println("Altura: " + altura);
        System.out.printf("Área Lateral: %.2f\n", calcularAreaLateral());
        System.out.printf("Área Total: %.2f\n", calcularAreaTotal());
        System.out.printf("Volume: %.2f\n", calcularVolume());
    }
}

