package Exercicio5;

public class Paralelepipedo {
    private double altura;
    private double largura;
    private double comprimento;

    public Paralelepipedo(double altura, double largura, double comprimento) {
        if (altura < 0 || largura < 0 || comprimento < 0) {
            throw new IllegalArgumentException("Valores não podem ser negativos.");
        }
        this.altura = altura;
        this.largura = largura;
        this.comprimento = comprimento;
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

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        if (largura < 0) {
            throw new IllegalArgumentException("A largura não pode ser negativa.");
        }
        this.largura = largura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        if (comprimento < 0) {
            throw new IllegalArgumentException("O comprimento não pode ser negativo.");
        }
        this.comprimento = comprimento;
    }

    public double calcularVolume() {
        return altura * largura * comprimento;
    }

    public double calcularArea() {
        return 2 * (altura * largura + altura * comprimento + largura * comprimento);
    }

    public void exibirDados() {
        System.out.println("Altura: " + altura);
        System.out.println("Largura: " + largura);
        System.out.println("Comprimento: " + comprimento);
        System.out.printf("Volume: %.2f\n", calcularVolume());
        System.out.printf("Área: %.2f\n", calcularArea());
    }
}

